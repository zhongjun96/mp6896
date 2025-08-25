package com.test.mp;

import com.baomidou.mybatisplus.annotation.*;
import com.baomidou.mybatisplus.extension.activerecord.Model;
import lombok.*;

/**
 * @author DaiTu
 * @date 2022-06-16 10:42:23
 */
@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
@EqualsAndHashCode(callSuper = true)
@TableName(value = "sys_account_step_relation")
public class AccountStepRelation extends Model<AccountStepRelation> {
    private static final long serialVersionUID = 199434430365352520L;

    /**
     * 账号和步骤的关联关系
     **/
    @TableId(value = "id", type = IdType.AUTO)
    private Long id;


    /**
     * 账号id
     **/
    @TableField(value = "account_id")
    private Long accountId;


    /**
     * 步骤id
     **/
    @TableField(value = "step_id")
    private Long stepId;


    /**
     * 公司id
     **/
    @TableField(value = "company_id", fill = FieldFill.INSERT)
    private Long companyId;


    public static final String COL_ID = "id";

    public static final String COL_ACCOUNT_ID = "account_id";

    public static final String COL_STEP_ID = "step_id";

    public static final String COL_COMPANY_ID = "company_id";
}

