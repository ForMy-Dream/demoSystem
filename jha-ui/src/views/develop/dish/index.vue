<template>
  <div class="app-container">
    <el-form
      :model="queryParams"
      ref="queryForm"
      size="small"
      :inline="true"
      v-show="showSearch"
      label-width="68px"
    >
      <el-form-item label="菜品名称" prop="name">
        <el-input
          v-model="queryParams.name"
          placeholder="请输入菜品名称"
          clearable
          @keyup.enter.native="handleQuery"
        />
      </el-form-item>
      <el-form-item label="状态" prop="status">
        <el-select
          v-model="queryParams.status"
          placeholder="请选择状态(0正常 1停用)"
          clearable
        >
          <el-option
            v-for="dict in dict.type.dish_state"
            :key="dict.value"
            :label="dict.label"
            :value="dict.value"
          />
        </el-select>
      </el-form-item>
      <el-form-item>
        <el-button
          type="primary"
          icon="el-icon-search"
          size="mini"
          @click="handleQuery"
          >搜索</el-button
        >
        <el-button icon="el-icon-refresh" size="mini" @click="resetQuery"
          >重置</el-button
        >
      </el-form-item>
    </el-form>

    <el-row :gutter="10" class="mb8">
      <el-col :span="1.5">
        <el-button
          type="primary"
          plain
          icon="el-icon-plus"
          size="mini"
          @click="handleAdd"
          v-hasPermi="['develop:dish:add']"
          >新增</el-button
        >
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="success"
          plain
          icon="el-icon-edit"
          size="mini"
          :disabled="single"
          @click="handleUpdate"
          v-hasPermi="['develop:dish:edit']"
          >修改</el-button
        >
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="danger"
          plain
          icon="el-icon-delete"
          size="mini"
          :disabled="multiple"
          @click="handleDelete"
          v-hasPermi="['develop:dish:remove']"
          >删除</el-button
        >
      </el-col>
      <el-col :span="1.5">
        <el-button
          type="warning"
          plain
          icon="el-icon-download"
          size="mini"
          @click="handleExport"
          v-hasPermi="['develop:dish:export']"
          >导出</el-button
        >
      </el-col>
      <right-toolbar
        :showSearch.sync="showSearch"
        @queryTable="getList"
      ></right-toolbar>
    </el-row>

    <el-table
      v-loading="loading"
      :data="dishList"
      @selection-change="handleSelectionChange"
    >
      <el-table-column type="selection" width="55" align="center" />
      <el-table-column label="菜品ID" align="center" prop="id" />
      <el-table-column label="菜品名称" align="center" prop="name" />
      <el-table-column label="菜品价格" align="center">
        <template slot-scope="scope">
          <span>{{ scope.row.price }}元</span>
        </template>
      </el-table-column>
      <el-table-column label="菜品图片" align="center" prop="image" width="100">
        <template slot-scope="scope">
          <image-preview :src="scope.row.image" :width="50" :height="50" />
        </template>
      </el-table-column>
      <el-table-column label="菜品描述" align="center" prop="description" />
      <el-table-column label="库存数量" align="center" prop="stockQuantity" />
      <el-table-column label="销量" align="center" prop="salesVolume" />
      <el-table-column label="状态" align="center" prop="status">
        <template slot-scope="scope">
          <dict-tag :options="dict.type.dish_state" :value="scope.row.status" />
        </template>
      </el-table-column>
      <el-table-column label="更新时间" align="center" prop="updateTime">
        <template slot-scope="scope">
          <span>{{
            parseTime(scope.row.updateTime, "{y}-{m}-{d} {h}:{i}:{s}")
          }}</span>
        </template>
      </el-table-column>
      <el-table-column label="备注" align="center" prop="remark" />
      <el-table-column
        label="操作"
        align="center"
        class-name="small-padding fixed-width"
      >
        <template slot-scope="scope">
          <el-button
            size="mini"
            type="text"
            icon="el-icon-edit"
            @click="handleUpdate(scope.row)"
            v-hasPermi="['develop:dish:edit']"
            >修改</el-button
          >
          <el-button
            size="mini"
            type="text"
            icon="el-icon-delete"
            @click="handleDelete(scope.row)"
            v-hasPermi="['develop:dish:remove']"
            >删除</el-button
          >
        </template>
      </el-table-column>
    </el-table>

    <pagination
      v-show="total > 0"
      :total="total"
      :page.sync="queryParams.pageNum"
      :limit.sync="queryParams.pageSize"
      @pagination="getList"
    />

    <!-- 添加或修改菜品信息对话框 -->
    <el-dialog :title="title" :visible.sync="open" width="500px" append-to-body>
      <el-form ref="form" :model="form" :rules="rules" label-width="80px">
        <el-form-item label="菜品名称" prop="name">
          <el-input v-model="form.name" placeholder="请输入菜品名称" />
        </el-form-item>
        <el-form-item label="菜品价格" prop="price">
          <el-input v-model="form.price" placeholder="请输入菜品价格" />
        </el-form-item>
        <el-form-item label="菜品图片" prop="image">
          <image-upload v-model="form.image" />
        </el-form-item>
        <el-form-item label="菜品描述" prop="description">
          <el-input
            v-model="form.description"
            type="textarea"
            placeholder="请输入内容"
          />
        </el-form-item>
        <el-form-item label="库存数量" prop="stockQuantity">
          <el-input v-model="form.stockQuantity" placeholder="请输入库存数量" />
        </el-form-item>
        <el-form-item label="销量" prop="salesVolume">
          <el-input v-model="form.salesVolume" placeholder="请输入销量" />
        </el-form-item>
        <el-form-item label="状态" prop="status">
          <el-select
            v-model="form.status"
            placeholder="请选择状态(0正常 1停用)"
          >
            <el-option
              v-for="dict in dict.type.dish_state"
              :key="dict.value"
              :label="dict.label"
              :value="dict.value"
            ></el-option>
          </el-select>
        </el-form-item>
        <!-- <el-form-item label="删除标志(0存在 2删除)" prop="delFlag">
          <el-input v-model="form.delFlag" placeholder="请输入删除标志(0存在 2删除)" />
        </el-form-item> -->
        <el-form-item label="备注" prop="remark">
          <el-input
            v-model="form.remark"
            type="textarea"
            placeholder="请输入内容"
          />
        </el-form-item>
        <el-divider content-position="center">菜品口味信息</el-divider>
        <el-row :gutter="10" class="mb8">
          <el-col :span="1.5">
            <el-button
              type="primary"
              icon="el-icon-plus"
              size="mini"
              @click="handleAddDishFlavor"
              >添加</el-button
            >
          </el-col>
          <el-col :span="1.5">
            <el-button
              type="danger"
              icon="el-icon-delete"
              size="mini"
              @click="handleDeleteDishFlavor"
              >删除</el-button
            >
          </el-col>
        </el-row>
        <el-table
          :data="dishFlavorList"
          :row-class-name="rowDishFlavorIndex"
          @selection-change="handleDishFlavorSelectionChange"
          ref="dishFlavor"
        >
          <el-table-column type="selection" width="50" align="center" />
          <el-table-column
            label="序号"
            align="center"
            prop="index"
            width="50"
          />
          <el-table-column label="口味名称" prop="flavorName" width="150">
            <template slot-scope="scope">
              <el-select
                v-model="scope.row.flavorName"
                placeholder="请选择口味名称"
                @change="handleFlavorNameChange(scope.row)"
              >
                <el-option
                  v-for="dict in dishFlavorListSelect"
                  :key="dict.name"
                  :label="dict.name"
                  :value="dict.name"
                ></el-option>
              </el-select>
            </template>
          </el-table-column>

          <el-table-column label="口味值" prop="flavorValue" width="150">
            <template slot-scope="scope">
              <el-select
                v-model="scope.row.flavorValue"
                placeholder="请选择口味值"
                v-if="getFlavorValues(scope.row.flavorName).length > 0"
                multiple="true"
              >
                <el-option
                  v-for="value in getFlavorValues(scope.row.flavorName)"
                  :key="value"
                  :label="value"
                  :value="value"
                ></el-option>
              </el-select>
              <el-input
                v-model="scope.row.flavorValue"
                placeholder="请输入口味值"
                v-else
              />
            </template>
          </el-table-column>
          <!-- <el-table-column label="口味类型" prop="flavorType" width="150">
            <template slot-scope="scope">
              <el-select v-model="scope.row.flavorType" placeholder="请选择口味类型">
                <el-option label="请选择字典生成" value="" />
              </el-select>
            </template>
          </el-table-column> -->
          <el-table-column label="附加价格" prop="additionalPrice" width="150">
            <template slot-scope="scope">
              <el-input
                v-model="scope.row.additionalPrice"
                placeholder="请输入附加价格"
              />
            </template>
          </el-table-column>
          <el-table-column label="是否默认口味" prop="isDefault" width="150">
            <template slot-scope="scope">
              <el-input
                v-model="scope.row.isDefault"
                placeholder="请输入是否默认口味(0否 1是)"
              />
            </template>
          </el-table-column>
          <el-table-column label="排序" prop="sortOrder" width="150">
            <template slot-scope="scope">
              <el-input
                v-model="scope.row.sortOrder"
                placeholder="请输入排序"
              />
            </template>
          </el-table-column>
          <!-- <el-table-column label="状态" prop="status" width="150">
            <template slot-scope="scope">
              <el-select v-model="scope.row.status" placeholder="请选择状态(0正常 1停用)">
                <el-option label="请选择字典生成" value="" />
              </el-select>
            </template>
          </el-table-column> -->
        </el-table>
      </el-form>
      <div slot="footer" class="dialog-footer">
        <el-button type="primary" @click="submitForm">确 定</el-button>
        <el-button @click="cancel">取 消</el-button>
      </div>
    </el-dialog>
  </div>
</template>

<script>
import {
  listDish,
  getDish,
  delDish,
  addDish,
  updateDish,
} from "@/api/develop/dish";

export default {
  name: "Dish",
  dicts: ["dish_state"],
  data() {
    return {
      // 遮罩层
      loading: true,
      // 选中数组
      ids: [],
      // 子表选中数据
      checkedDishFlavor: [],
      // 非单个禁用
      single: true,
      // 非多个禁用
      multiple: true,
      // 显示搜索条件
      showSearch: true,
      // 总条数
      total: 0,
      // 菜品信息表格数据
      dishList: [],
      // 菜品口味表格数据
      dishFlavorList: [],
      // 弹出层标题
      title: "",
      // 是否显示弹出层
      open: false,
      // 查询参数
      queryParams: {
        pageNum: 1,
        pageSize: 10,
        name: null,
        status: null,
      },
      dishFlavorListSelect: [
        {
          name: "辣度",
          value: ["微辣", "中辣", "特辣", "不辣"],
        },
        {
          name: "忌口",
          value: ["不要葱", "不要蒜", "不要香菜", "不要辣椒"],
        },
        {
          name: "甜度",
          value: ["无糖", "少糖", "正常", "多糖"],
        },
      ],
      // 表单参数
      form: {},
      // 表单校验
      rules: {
        name: [
          { required: true, message: "菜品名称不能为空", trigger: "blur" },
        ],
        price: [
          { required: true, message: "菜品价格不能为空", trigger: "blur" },
        ],
      },
    };
  },
  created() {
    this.getList();
  },
  methods: {
    /** 获取指定口味名称对应的口味值列表 */
    getFlavorValues(flavorName) {
      const flavor = this.dishFlavorListSelect.find(
        (item) => item.name === flavorName
      );
      return flavor ? flavor.value : [];
    },

    /** 口味名称变更处理 */
    handleFlavorNameChange(row) {
      // 清空之前选择的口味值
      row.flavorValue = "";
    },
    /** 查询菜品信息列表 */
    getList() {
      this.loading = true;
      listDish(this.queryParams).then((response) => {
        this.dishList = response.rows;
        this.total = response.total;
        this.loading = false;
      });
    },
    // 取消按钮
    cancel() {
      this.open = false;
      this.reset();
    },
    // 表单重置
    reset() {
      this.form = {
        id: null,
        name: null,
        price: null,
        image: null,
        description: null,
        categoryId: null,
        cookingTime: null,
        spicyLevel: null,
        isRecommend: null,
        isHot: null,
        stockQuantity: null,
        salesVolume: null,
        status: null,
        delFlag: null,
        createBy: null,
        createTime: null,
        updateBy: null,
        updateTime: null,
        remark: null,
      };
      this.dishFlavorList = [];
      this.resetForm("form");
    },
    /** 搜索按钮操作 */
    handleQuery() {
      this.queryParams.pageNum = 1;
      this.getList();
    },
    /** 重置按钮操作 */
    resetQuery() {
      this.resetForm("queryForm");
      this.handleQuery();
    },
    // 多选框选中数据
    handleSelectionChange(selection) {
      this.ids = selection.map((item) => item.id);
      this.single = selection.length !== 1;
      this.multiple = !selection.length;
    },
    /** 新增按钮操作 */
    handleAdd() {
      this.reset();
      this.open = true;
      this.title = "添加菜品信息";
    },
    /** 修改按钮操作 */
    handleUpdate(row) {
      this.reset();
      const id = row.id || this.ids;
      getDish(id).then((response) => {
        this.form = response.data;
        this.dishFlavorList = response.data.dishFlavorList;
        // 将口味列表中的字符串转为数组
        if (this.dishFlavorList) {
          this.dishFlavorList.forEach((item) => {
          item.flavorValue = item.flavorValue.split(",");
        });
        }

        this.open = true;
        this.title = "修改菜品信息";
      });
    },
    /** 提交按钮 */
    submitForm() {
      this.$refs["form"].validate((valid) => {
        if (valid) {
          this.form.dishFlavorList = this.dishFlavorList;
          //将口味列表中的值转为字符串
          this.form.dishFlavorList.forEach((item) => {
            item.flavorValue = item.flavorValue.join(",");
          });
          if (this.form.id != null) {
            updateDish(this.form).then((response) => {
              this.$modal.msgSuccess("修改成功");
              this.open = false;
              this.getList();
            });
          } else {
            addDish(this.form).then((response) => {
              this.$modal.msgSuccess("新增成功");
              this.open = false;
              this.getList();
            });
          }
        }
      });
    },
    /** 删除按钮操作 */
    handleDelete(row) {
      const ids = row.id || this.ids;
      this.$modal
        .confirm('是否确认删除菜品信息编号为"' + ids + '"的数据项？')
        .then(function () {
          return delDish(ids);
        })
        .then(() => {
          this.getList();
          this.$modal.msgSuccess("删除成功");
        })
        .catch(() => {});
    },
    /** 菜品口味序号 */
    rowDishFlavorIndex({ row, rowIndex }) {
      row.index = rowIndex + 1;
    },
    /** 菜品口味添加按钮操作 */
    handleAddDishFlavor() {
      let obj = {};
      obj.flavorName = "";
      obj.flavorValue = "";
      obj.flavorType = "";
      obj.additionalPrice = "";
      obj.isDefault = "";
      obj.sortOrder = "";
      obj.status = "";
      obj.remark = "";
      this.dishFlavorList.push(obj);
    },
    /** 菜品口味删除按钮操作 */
    handleDeleteDishFlavor() {
      if (this.checkedDishFlavor.length == 0) {
        this.$modal.msgError("请先选择要删除的菜品口味数据");
      } else {
        const dishFlavorList = this.dishFlavorList;
        const checkedDishFlavor = this.checkedDishFlavor;
        this.dishFlavorList = dishFlavorList.filter(function (item) {
          return checkedDishFlavor.indexOf(item.index) == -1;
        });
      }
    },
    /** 复选框选中数据 */
    handleDishFlavorSelectionChange(selection) {
      this.checkedDishFlavor = selection.map((item) => item.index);
    },
    /** 导出按钮操作 */
    handleExport() {
      this.download(
        "develop/dish/export",
        {
          ...this.queryParams,
        },
        `dish_${new Date().getTime()}.xlsx`
      );
    },
  },
};
</script>
