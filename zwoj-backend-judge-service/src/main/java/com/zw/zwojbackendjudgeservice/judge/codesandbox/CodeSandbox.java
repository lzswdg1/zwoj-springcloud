package com.zw.zwojbackendjudgeservice.judge.codesandbox;

import com.zw.zwojbackendmodel.model.codesandbox.ExecuteCodeRequest;
import com.zw.zwojbackendmodel.model.codesandbox.ExecuteCodeResponse;

/**
 * 代码沙箱接口定义
 */
public interface CodeSandbox {

    /**
     * 执行代码
     *
     * @param executeCodeRequest
     * @return
     */
    ExecuteCodeResponse executeCode(ExecuteCodeRequest executeCodeRequest);
}
