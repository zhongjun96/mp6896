package com.test.mp;

import jakarta.annotation.Resource;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.context.junit.jupiter.SpringExtension;

import java.util.ArrayList;
import java.util.List;

@ExtendWith(SpringExtension.class)
@SpringBootTest
class MpApplicationTests {

    @Resource
    private AccountStepRelationMapper accountStepRelationMapper;

    @Test
    void test() {
        List<AccountStepRelation> list = new ArrayList<>();
        list.add(AccountStepRelation.builder().id(1950354444940083200L).accountId(1L).stepId(0L).companyId(1L).build());
        list.add(AccountStepRelation.builder().id(1950354444940083201L).accountId(1L).stepId(1111L).companyId(1L).build());
        list.add(AccountStepRelation.builder().id(1950354444940083202L).accountId(1L).stepId(2222L).companyId(1L).build());
        list.add(AccountStepRelation.builder().id(1950354444940083203L).accountId(1L).stepId(3333L).companyId(1L).build());
        list.add(AccountStepRelation.builder().id(1950354444940083204L).accountId(1L).stepId(4444L).companyId(1L).build());
        list.add(AccountStepRelation.builder().id(1950354444940083205L).accountId(1L).stepId(5555L).companyId(1L).build());
        accountStepRelationMapper.insert(list);
        for (AccountStepRelation l : list) {
            System.out.println(l.getId());
        }
    }

}
