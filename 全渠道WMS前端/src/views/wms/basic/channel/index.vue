<template>
  <div class="app-container">
    <el-card>
      <el-form :model="queryParams" ref="queryRef" :inline="true" label-width="80px">
        <el-form-item label="渠道编号" prop="channelCode">
          <el-input
            v-model="queryParams.channelCode"
            placeholder="请输入渠道编号"
            clearable
            @keyup.enter="handleQuery"
          />
        </el-form-item>
        <el-form-item label="渠道名称" prop="channelName">
          <el-input
            v-model="queryParams.channelName"
            placeholder="请输入渠道名称"
            clearable
            @keyup.enter="handleQuery"
          />
        </el-form-item>
        <el-form-item label="渠道类型" prop="channelType">
          <el-select v-model="queryParams.channelType" placeholder="请选择渠道类型" clearable style="width:140px">
            <el-option
              v-for="dict in channel_type"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select v-model="queryParams.status" placeholder="请选择状态" clearable style="width:100px">
            <el-option label="启用" :value="1" />
            <el-option label="禁用" :value="0" />
          </el-select>
        </el-form-item>
        <el-form-item>
          <el-button type="primary" icon="Search" @click="handleQuery">搜索</el-button>
          <el-button icon="Refresh" @click="resetQuery">重置</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card class="mt20">
      <el-row :gutter="10" class="mb8" type="flex" justify="space-between">
        <el-col :span="6"><span style="font-size: large">渠道管理</span></el-col>
        <el-col :span="1.5">
          <el-button
            type="primary"
            plain
            icon="Plus"
            @click="handleAdd"
            v-hasPermi="['wms:channel:edit']"
          >新增</el-button>
          <el-button
            type="warning"
            plain
            icon="Download"
            @click="handleExport"
            v-hasPermi="['wms:channel:list']"
          >导出</el-button>
        </el-col>
      </el-row>

      <el-table v-loading="loading" :data="channelList" border class="mt20" empty-text="暂无渠道数据">
        <el-table-column label="渠道编号" prop="channelCode" width="120" />
        <el-table-column label="渠道名称" prop="channelName" min-width="150" />
        <el-table-column label="渠道类型" prop="channelType" width="120">
          <template #default="scope">
            <dict-tag :options="channel_type" :value="scope.row.channelType" />
          </template>
        </el-table-column>
        <el-table-column label="状态" prop="status" width="80">
          <template #default="scope">
            <el-tag :type="scope.row.status === 1 ? 'success' : 'danger'">
              {{ scope.row.status === 1 ? '启用' : '禁用' }}
            </el-tag>
          </template>
        </el-table-column>
        <el-table-column label="负责人" prop="contactPerson" width="100" />
        <el-table-column label="联系电话" prop="mobile" width="130" />
        <el-table-column label="渠道地址" prop="address" min-width="180" show-overflow-tooltip />
        <el-table-column label="备注" prop="remark" min-width="120" show-overflow-tooltip />
        <el-table-column label="操作" align="right" class-name="small-padding fixed-width" width="150">
          <template #default="scope">
            <el-button link type="primary" icon="Edit" @click="handleUpdate(scope.row)" v-hasPermi="['wms:channel:edit']">修改</el-button>
            <el-button link type="danger" icon="Delete" @click="handleDelete(scope.row)" v-hasPermi="['wms:channel:edit']">删除</el-button>
          </template>
        </el-table-column>
      </el-table>

      <el-row>
        <pagination
          v-show="total > 0"
          :total="total"
          v-model:page="queryParams.pageNum"
          v-model:limit="queryParams.pageSize"
          @pagination="getList"
        />
      </el-row>
    </el-card>

    <!-- 新增/修改渠道抽屉 -->
    <el-drawer :title="title" v-model="open" append-to-body size="50%">
      <el-form ref="channelRef" :model="form" :rules="rules" label-width="90px">
        <el-form-item label="渠道编号" prop="channelCode">
          <el-input v-model="form.channelCode" placeholder="请输入渠道编号，如 CH001" />
        </el-form-item>
        <el-form-item label="渠道名称" prop="channelName">
          <el-input v-model="form.channelName" placeholder="请输入渠道名称，如 天猫旗舰店" />
        </el-form-item>
        <el-form-item label="渠道类型" prop="channelType">
          <el-select v-model="form.channelType" placeholder="请选择渠道类型" style="width:100%">
            <el-option
              v-for="dict in channel_type"
              :key="dict.value"
              :label="dict.label"
              :value="parseInt(dict.value)"
            />
          </el-select>
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-radio-group v-model="form.status">
            <el-radio :label="1">启用</el-radio>
            <el-radio :label="0">禁用</el-radio>
          </el-radio-group>
        </el-form-item>
        <el-form-item label="负责人" prop="contactPerson">
          <el-input v-model="form.contactPerson" placeholder="请输入负责人姓名" />
        </el-form-item>
        <el-form-item label="联系电话" prop="mobile">
          <el-input v-model="form.mobile" placeholder="请输入联系电话" />
        </el-form-item>
        <el-form-item label="渠道地址" prop="address">
          <el-input v-model="form.address" placeholder="请输入渠道地址（平台链接或实体地址）" />
        </el-form-item>
        <el-form-item label="备注" prop="remark">
          <el-input v-model="form.remark" type="textarea" :rows="3" placeholder="请输入备注信息" />
        </el-form-item>
      </el-form>
      <template #footer>
        <div class="dialog-footer">
          <el-button :loading="buttonLoading" type="primary" @click="submitForm">确 定</el-button>
          <el-button @click="cancel">取 消</el-button>
        </div>
      </template>
    </el-drawer>
  </div>
</template>

<script setup name="Channel">
import { listChannel, getChannel, delChannel, addChannel, updateChannel } from '@/api/wms/channel'

const { proxy } = getCurrentInstance()
const { channel_type } = proxy.useDict('channel_type')

const channelList = ref([])
const open = ref(false)
const buttonLoading = ref(false)
const loading = ref(true)
const total = ref(0)
const title = ref('')

const data = reactive({
  form: {},
  queryParams: {
    pageNum: 1,
    pageSize: 10,
    channelCode: undefined,
    channelName: undefined,
    channelType: undefined,
    status: undefined,
  },
  rules: {
    channelCode: [{ required: true, message: '渠道编号不能为空', trigger: 'blur' }],
    channelName: [{ required: true, message: '渠道名称不能为空', trigger: 'blur' }],
    channelType: [{ required: true, message: '渠道类型不能为空', trigger: 'change' }],
  }
})

const { queryParams, form, rules } = toRefs(data)

/** 查询渠道列表 */
function getList() {
  loading.value = true
  listChannel(queryParams.value).then(response => {
    channelList.value = response.rows
    total.value = response.total
    loading.value = false
  })
}

function cancel() {
  open.value = false
  reset()
}

function reset() {
  form.value = {
    id: null,
    channelCode: null,
    channelName: null,
    channelType: null,
    status: 1,
    contactPerson: null,
    mobile: null,
    address: null,
    warehouseId: null,
    remark: null,
  }
  proxy.resetForm('channelRef')
}

function handleQuery() {
  queryParams.value.pageNum = 1
  getList()
}

function resetQuery() {
  proxy.resetForm('queryRef')
  handleQuery()
}

function handleAdd() {
  reset()
  open.value = true
  title.value = '新增渠道'
}

function handleUpdate(row) {
  reset()
  getChannel(row.id).then(response => {
    form.value = response.data
    open.value = true
    title.value = '修改渠道'
  })
}

function submitForm() {
  proxy.$refs['channelRef'].validate(valid => {
    if (valid) {
      buttonLoading.value = true
      if (form.value.id != null) {
        updateChannel(form.value).then(() => {
          proxy.$modal.msgSuccess('修改成功')
          open.value = false
          getList()
        }).finally(() => { buttonLoading.value = false })
      } else {
        addChannel(form.value).then(() => {
          proxy.$modal.msgSuccess('新增成功')
          open.value = false
          getList()
        }).finally(() => { buttonLoading.value = false })
      }
    }
  })
}

function handleDelete(row) {
  proxy.$modal.confirm('确认删除渠道【' + row.channelName + '】吗？').then(() => {
    return delChannel(row.id)
  }).then(() => {
    getList()
    proxy.$modal.msgSuccess('删除成功')
  })
}

function handleExport() {
  proxy.download('wms/channel/export', { ...queryParams.value }, `channel_${new Date().getTime()}.xlsx`)
}

getList()
</script>
