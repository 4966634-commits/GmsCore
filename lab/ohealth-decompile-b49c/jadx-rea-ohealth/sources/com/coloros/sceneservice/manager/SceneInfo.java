package com.coloros.sceneservice.manager;

import android.os.Bundle;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;

/* loaded from: classes9.dex */
public class SceneInfo {
    private Bundle mPolicyData;
    private int mSceneId;

    public SceneInfo(int i) {
        this.mSceneId = i;
    }

    public Bundle getPolicyData() {
        return this.mPolicyData;
    }

    public int getSceneId() {
        return this.mSceneId;
    }

    public void setPolicyData(Bundle bundle) {
        this.mPolicyData = bundle;
    }

    public String toString() {
        return "SceneInfo{mSceneId=" + this.mSceneId + ", mPolicyData=" + this.mPolicyData + AbstractJsonLexerKt.END_OBJ;
    }
}
