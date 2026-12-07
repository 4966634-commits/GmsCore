package com.heytap.health.home.homecard;

import androidx.annotation.Keep;
import androidx.annotation.NonNull;

@Keep
/* loaded from: classes10.dex */
public class RecommendData {
    public String content;
    public String img;

    @NonNull
    public String toString() {
        return "RecommendData:(content:" + this.content + ",link:" + this.img + ")";
    }
}
