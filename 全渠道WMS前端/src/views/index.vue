<template>
  <div class="app-container home">
    <!-- 项目介绍主模块 -->
    <el-row class="pl20 pr20 pb20 pt20" :gutter="10">
      <el-col :span="24">
        <el-card shadow="always" style="padding-bottom: 20px;font-size: 14px">
          <div slot="header">
            <span style="font-size: large;font-weight: bold">项目介绍 - 全渠道库存管理系统</span>
          </div>
          <div style="padding: 10px 20px;">
            <!-- 项目背景 -->
            <div style="margin-bottom: 15px;">
              <h4 style="color: #1482f0;margin: 10px 0;">一、项目背景</h4>
              <p style="line-height: 1.8;">
                在新零售业态快速发展的背景下，中小型企业的销售渠道逐渐从单一线下门店拓展为“线上电商平台+线下实体门店+分销渠道”的全渠道模式，但传统库存管理模式已无法适配该业务形态：一方面，各渠道库存数据孤立存储，形成“数据孤岛”，导致企业无法掌握全局库存状态，易出现库存积压或断货；另一方面，多渠道订单并发处理时易引发“库存超卖”问题，且人工同步渠道库存效率低、误差率高，严重影响企业运营效率和客户体验。基于此，本项目以中小型企业的实际业务需求为导向，设计并实现一套轻量化、易部署的全渠道库存管理系统，旨在解决传统库存管理的核心痛点。
              </p>
            </div>
            <!-- 项目目标 -->
            <div style="margin-bottom: 15px;">
              <h4 style="color: #1482f0;margin: 10px 0;">二、项目目标</h4>
              <p style="line-height: 1.8;">
                本项目聚焦中小型企业全渠道库存管理的核心诉求，通过软件工程方法完成系统设计与实现，最终达成以下目标：<br>
                1. 业务层面：打破渠道间库存数据壁垒，实现多仓库、多渠道库存的统一管理，解决库存超卖、数据不一致、预警不及时等问题；<br>
                2. 技术层面：掌握前后端分离的B/S架构设计方法，熟练运用Spring Boot、Vue.js等主流技术完成全栈开发，并整合Redis提升系统性能与并发处理能力；<br>
                3. 成果层面：输出一套符合软件工程规范、可运行的系统原型，以及完整的毕业设计文档，满足中小型企业全渠道库存管理的核心业务需求。
              </p>
            </div>
            <!-- 核心功能 -->
            <div style="margin-bottom: 15px;">
              <h4 style="color: #1482f0;margin: 10px 0;">三、系统核心功能</h4>
              <p style="line-height: 1.8;">
                本系统采用前后端分离架构，核心功能分为<strong>后台管理端</strong>（核心）和<strong>数据可视化端</strong>（集成于后台）两大模块：<br>
                ▶ 基础数据管理：商品/仓库/渠道信息增删改查、基础参数配置；<br>
                ▶ 库存核心管理：全局库存视图、自动同步、安全预警、订单/出入库管理、超卖防控；<br>
                ▶ 数据可视化：库存概览、预警看板、变动趋势图表展示。
              </p>
            </div>
            <!-- 技术架构 -->
            <div style="margin-bottom: 15px;">
              <h4 style="color: #1482f0;margin: 10px 0;">四、技术架构</h4>
              <table style="width: 100%;border-collapse: collapse;border: 1px solid #ebeef5;">
                <thead>
                  <tr style="background: #f5f7fa;">
                    <th style="padding: 8px;border: 1px solid #ebeef5;text-align: center;">架构层级</th>
                    <th style="padding: 8px;border: 1px solid #ebeef5;text-align: center;">技术选型</th>
                    <th style="padding: 8px;border: 1px solid #ebeef5;text-align: center;">核心作用</th>
                  </tr>
                </thead>
                <tbody>
                  <tr>
                    <td style="padding: 8px;border: 1px solid #ebeef5;text-align: center;">后端框架</td>
                    <td style="padding: 8px;border: 1px solid #ebeef5;text-align: center;">Spring Boot + MyBatis-Plus</td>
                    <td style="padding: 8px;border: 1px solid #ebeef5;text-align: center;">快速搭建后端服务，简化数据库操作</td>
                  </tr>
                  <tr>
                    <td style="padding: 8px;border: 1px solid #ebeef5;text-align: center;">前端框架</td>
                    <td style="padding: 8px;border: 1px solid #ebeef5;text-align: center;">Vue 3.x + Element Plus</td>
                    <td style="padding: 8px;border: 1px solid #ebeef5;text-align: center;">构建简洁易用的前端管理界面</td>
                  </tr>
                  <tr>
                    <td style="padding: 8px;border: 1px solid #ebeef5;text-align: center;">数据库</td>
                    <td style="padding: 8px;border: 1px solid #ebeef5;text-align: center;">MySQL 5.7+</td>
                    <td style="padding: 8px;border: 1px solid #ebeef5;text-align: center;">存储核心业务数据</td>
                  </tr>
                  <tr>
                    <td style="padding: 8px;border: 1px solid #ebeef5;text-align: center;">缓存中间件</td>
                    <td style="padding: 8px;border: 1px solid #ebeef5;text-align: center;">Redis</td>
                    <td style="padding: 8px;border: 1px solid #ebeef5;text-align: center;">防控库存超卖、提升查询性能</td>
                  </tr>
                </tbody>
              </table>
            </div>
            <!-- 项目价值 -->
            <div>
              <h4 style="color: #1482f0;margin: 10px 0;">五、项目价值</h4>
              <p style="line-height: 1.8;">
                1. 解决核心业务痛点：打破“数据孤岛”，库存同步误差率降至0，彻底解决超卖问题；<br>
                2. 提升运营效率：替代人工库存同步，库存更新耗时从分钟级降至秒级；<br>
                3. 降低经营风险：安全库存预警提前提醒补货，减少断货/积压风险；<br>
                4. 技术复用性高：基于若依WMS开源框架定制，代码规范、易扩展维护。
              </p>
            </div>
          </div>
        </el-card>
      </el-col>
    </el-row>
  </div>
</template>

<script setup name="Index">
// 清空无关逻辑，仅保留基础结构
</script>

<style scoped lang="scss">
.home {
  blockquote {
    padding: 10px 20px;
    margin: 0 0 20px;
    font-size: 17.5px;
    border-left: 5px solid #eee;
  }
  hr {
    margin-top: 20px;
    margin-bottom: 20px;
    border: 0;
    border-top: 1px solid #eee;
  }
  .col-item {
    margin-bottom: 20px;
  }

  ul {
    padding: 0;
    margin: 0;
  }

  font-family: "open sans", "Helvetica Neue", Helvetica, Arial, sans-serif;
  font-size: 13px;
  color: #676a6c;
  overflow-x: hidden;

  ul {
    list-style-type: none;
  }

  h4 {
    margin-top: 0px;
  }

  h2 {
    margin-top: 10px;
    font-size: 26px;
    font-weight: 100;
  }

  p {
    margin: 0 0 10px;
  }
}
</style>