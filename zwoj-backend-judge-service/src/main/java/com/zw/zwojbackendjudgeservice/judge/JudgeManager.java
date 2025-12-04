package com.zw.zwojbackendjudgeservice.judge;

import com.zw.zwojbackendjudgeservice.judge.strategy.DefaultJudgeStrategy;
import com.zw.zwojbackendjudgeservice.judge.strategy.JavaLanguageJudgeStrategy;
import com.zw.zwojbackendjudgeservice.judge.strategy.JudgeContext;
import com.zw.zwojbackendjudgeservice.judge.strategy.JudgeStrategy;
import com.zw.zwojbackendmodel.model.codesandbox.JudgeInfo;
import com.zw.zwojbackendmodel.model.entity.QuestionSubmit;
import org.springframework.stereotype.Service;

/**
 * 判题管理（简化调用）
 */
@Service
public class JudgeManager {

    /**
     * 执行判题
     *
     * @param judgeContext
     * @return
     */
    JudgeInfo doJudge(JudgeContext judgeContext) {
        QuestionSubmit questionSubmit = judgeContext.getQuestionSubmit();
        String language = questionSubmit.getLanguage();
        JudgeStrategy judgeStrategy = new DefaultJudgeStrategy();
        if ("java".equals(language)) {
            judgeStrategy = new JavaLanguageJudgeStrategy();
        }
        return judgeStrategy.doJudge(judgeContext);
    }

}
