package com.nnk.springboot.controller;

import com.nnk.springboot.controllers.RuleNameController;
import com.nnk.springboot.domain.RuleName;
import com.nnk.springboot.service.RuleNameService;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.WebMvcTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

@WebMvcTest(controllers = RuleNameController.class, excludeAutoConfiguration = {
        org.springframework.boot.autoconfigure.security.servlet.SecurityAutoConfiguration.class
})
class RuleNameControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockBean
    private RuleNameService ruleNameService;

    @Test
    void listShouldReturnViewWithRuleNames() throws Exception {
        RuleName rule = new RuleName("Rule", "Desc", "{}", "Tpl", "SELECT 1", "1");
        rule.setId(1);
        when(ruleNameService.findAll()).thenReturn(List.of(rule));

        mockMvc.perform(get("/ruleName/list"))
                .andExpect(status().isOk())
                .andExpect(view().name("ruleName/list"))
                .andExpect(model().attributeExists("ruleNames"));
    }

    @Test
    void addFormShouldReturnAddView() throws Exception {
        mockMvc.perform(get("/ruleName/add"))
                .andExpect(status().isOk())
                .andExpect(view().name("ruleName/add"));
    }

    @Test
    void validateValidRuleShouldRedirectToList() throws Exception {
        when(ruleNameService.save(any(RuleName.class))).thenAnswer(inv -> inv.getArgument(0));

        mockMvc.perform(post("/ruleName/validate")
                        .param("name", "Rule")
                        .param("description", "Desc")
                        .param("json", "{}")
                        .param("template", "Tpl")
                        .param("sqlStr", "SELECT 1")
                        .param("sqlPart", "1"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/ruleName/list"));

        verify(ruleNameService).save(any(RuleName.class));
    }

    @Test
    void validateInvalidRuleShouldReturnAddView() throws Exception {
        mockMvc.perform(post("/ruleName/validate")
                        .param("name", ""))
                .andExpect(status().isOk())
                .andExpect(view().name("ruleName/add"));

        verify(ruleNameService, never()).save(any());
    }

    @Test
    void showUpdateFormShouldPopulateModel() throws Exception {
        RuleName rule = new RuleName("Rule", "Desc", "{}", "Tpl", "SELECT 1", "1");
        rule.setId(1);
        when(ruleNameService.findById(1)).thenReturn(rule);

        mockMvc.perform(get("/ruleName/update/1"))
                .andExpect(status().isOk())
                .andExpect(view().name("ruleName/update"))
                .andExpect(model().attributeExists("ruleName"));
    }

    @Test
    void updateValidRuleShouldRedirectToList() throws Exception {
        mockMvc.perform(post("/ruleName/update/1")
                        .param("name", "Rule2")
                        .param("description", "Desc2")
                        .param("json", "{}")
                        .param("template", "Tpl2")
                        .param("sqlStr", "SELECT 2")
                        .param("sqlPart", "2"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/ruleName/list"));

        verify(ruleNameService).save(any(RuleName.class));
    }

    @Test
    void deleteShouldCallServiceAndRedirect() throws Exception {
        mockMvc.perform(get("/ruleName/delete/1"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/ruleName/list"));

        verify(ruleNameService).deleteById(1);
    }
}
