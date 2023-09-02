<template>
  <el-form ref="form" :model="form" label-width="80px" style="margin-top: 25px">
<!--    <div v-for="(value, key) in configMap" :key="key">-->
<!--      <el-row>-->
<!--        <el-col :span="8" :offset="2">-->
<!--          <el-form-item :label="key" label-width="auto">-->
<!--            <el-input v-bind:value="value"></el-input>-->
<!--          </el-form-item>-->
<!--        </el-col>-->
<!--      </el-row>-->
<!--    </div>-->

    <!-- 动态input生成,遍历list-->
<!--    <div  v-for="item in list">-->
<!--      <el-form-item :label="item.propertyShow">-->
<!--        <el-input v-model="item.pvalue" :placeholder="item.propertyTips"></el-input>-->
<!--      </el-form-item>-->
<!--    </div>-->

    <p @click="addProperty">添加属性</p>

    <el-button type="primary" @click="submitForm">应用</el-button>
    <el-button @click="">取消</el-button>
  </el-form>
</template>
<script>
    export default {
        data() {
            return {
                list: [],
                title: ''
            }
        },
        created() {

        },
        methods: {
            submitForm() {

            },
            addProperty() {

            }
        }
    }
</script>
