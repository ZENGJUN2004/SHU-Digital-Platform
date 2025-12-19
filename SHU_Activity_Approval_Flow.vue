<template>
  <div class="activity-flow-container">
    <el-steps :active="activeStep" finish-status="success" simple style="margin-bottom: 20px">
      <el-step title="策划申报" />
      <el-step title="多级审批" />
      <el-step title="现场执行" />
      <el-step title="归档育人" />
    </el-steps>

    <el-card v-if="activeStep === 0" header="校园文化活动智能申报">
      <el-form :model="activityForm" label-width="120px">
        <el-form-item label="活动名称">
          <el-input v-model="activityForm.name" placeholder="请输入活动名称" />
        </el-form-item>
        <el-form-item label="活动场地">
          <el-select v-model="activityForm.venue" placeholder="AI推荐场地">
            <el-option label="校本部大礼堂" value="hall_1" />
            <el-option label="伟长楼" value="hall_2" />
          </el-select>
          <el-tag type="info" style="margin-left: 10px">AI赋能点：推荐场地/预算模板 </el-tag>
        </el-form-item>
        <el-form-item label="预计人数">
          <el-input-number v-model="activityForm.expectedPeople" @change="checkSecurityRisk" />
          <el-alert v-if="activityForm.expectedPeople > 500" title="安全提示：500人以上活动强制保卫处审批 " type="warning" show-icon :closable="false" style="margin-top: 10px" />
        </el-form-item>
        <el-form-item>
          <el-button type="primary" @click="submitApply">提交申请</el-button>
          <el-button @click="generatePosterByAI">AI生成宣传文案/海报 [cite: 55, 57]</el-button>
        </el-form-item>
      </el-form>
    </el-card>

    <el-card v-if="activeStep === 1" header="审批任务台">
      <el-table :data="approvalList">
        <el-table-column prop="name" label="活动名称" />
        <el-table-column prop="applicant" label="申报人" />
        <el-table-column label="AI风险评估">
          <template #default="scope">
            <el-tag :type="scope.row.riskLevel === 'HIGH' ? 'danger' : 'success'">
              {{ scope.row.riskLevel === 'HIGH' ? '高风险：人员密集' : '低风险' }}
            </el-tag>
            <span style="font-size: 12px; color: #999; margin-left: 5px">AI赋能点：标注高风险活动 </span>
          </template>
        </el-table-column>
        <el-table-column label="操作">
          <template #default="scope">
            <el-button size="small" type="success" @click="handleApprove(scope.row)">通过</el-button>
            <el-button size="small" type="danger">驳回</el-button>
          </template>
        </el-table-column>
      </el-table>
    </el-card>

    <el-card v-if="activeStep === 3" header="活动成果归档">
      <el-result icon="success" title="活动已完成" sub-title="AI已自动生成图文简报与15秒短视频 [cite: 55, 57]">
        <template #extra>
          <el-button type="primary">同步第二课堂 </el-button>
          <el-button>下载归档文件</el-button>
        </template>
      </el-result>
    </el-card>
  </div>
</template>

<script setup>
import { ref, reactive } from 'vue'
import { ElMessage } from 'element-plus'

const activeStep = ref(0)
const activityForm = reactive({
  name: '',
  venue: '',
  expectedPeople: 0
})

const approvalList = ref([
  { name: '“泮池杯”校园歌赛', applicant: '校学生会', riskLevel: 'HIGH' }
])

const checkSecurityRisk = () => {
  if (activityForm.expectedPeople > 500) {
    ElMessage.warning('检测到活动规模较大，系统已自动关联保卫处审批 ')
  }
}

const submitApply = () => {
  activeStep.value = 1
  ElMessage.success('申报已提交，进入多级审批流程 ')
}

const handleApprove = (row) => {
  activeStep.value = 3
  ElMessage.success('审批通过，已通知主办方进行宣传报名 ')
}

const generatePosterByAI = () => {
  ElMessage.info('AI正在根据活动信息生成视觉物料... [cite: 55]')
}
</script>

<style scoped>
.activity-flow-container { padding: 20px; background: #fff; min-height: 500px; }
</style>