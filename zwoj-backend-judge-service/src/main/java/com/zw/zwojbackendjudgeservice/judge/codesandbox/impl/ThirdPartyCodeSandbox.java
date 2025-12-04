package com.zw.zwojbackendjudgeservice.judge.codesandbox.impl;

import com.zw.zwojbackendjudgeservice.judge.codesandbox.CodeSandbox;
import com.zw.zwojbackendmodel.model.codesandbox.ExecuteCodeRequest;
import com.zw.zwojbackendmodel.model.codesandbox.ExecuteCodeResponse;

/**
 * 第三方代码沙箱（调用网上现成的代码沙箱）
 */
public class ThirdPartyCodeSandbox implements CodeSandbox {
    @Override
    public ExecuteCodeResponse executeCode(ExecuteCodeRequest executeCodeRequest) {
        System.out.println("第三方代码沙箱");
        return null;
    }
}
