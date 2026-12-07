package com.google.android.libraries.wear.protogen;

import com.google.android.libraries.wear.protogen.SettingSpec;
import com.google.android.libraries.wear.protogen.WatchSpecificSetting;
import com.google.common.collect.ImmutableList;
import com.oplus.aiunit.vision.f98;

/* loaded from: classes4.dex */
public final class c<T> extends WatchSpecificSetting.Builder<T> {
    public String a;
    public String b;
    public Class c;
    public ImmutableList d;
    public ImmutableList e;
    public Object f;
    public f98 g;
    public SettingSpec.FromBytesConverter h;

    @Override // com.google.android.libraries.wear.protogen.WatchSpecificSetting.Builder
    public final WatchSpecificSetting<T> build() {
        String str;
        Class cls;
        ImmutableList immutableList;
        ImmutableList immutableList2;
        String str2 = this.a;
        if (str2 != null && (str = this.b) != null && (cls = this.c) != null && (immutableList = this.d) != null && (immutableList2 = this.e) != null) {
            return new d(str2, str, cls, immutableList, immutableList2, this.f, this.g, this.h, null);
        }
        StringBuilder sb = new StringBuilder();
        if (this.a == null) {
            sb.append(" name");
        }
        if (this.b == null) {
            sb.append(" featureName");
        }
        if (this.c == null) {
            sb.append(" payloadType");
        }
        if (this.d == null) {
            sb.append(" readers");
        }
        if (this.e == null) {
            sb.append(" writers");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb.toString()));
    }

    @Override // com.google.android.libraries.wear.protogen.SettingSpec.Builder
    public final /* synthetic */ SettingSpec.Builder setFallbackValue(Object obj) {
        this.f = obj;
        return this;
    }

    @Override // com.google.android.libraries.wear.protogen.SettingSpec.Builder
    public final /* synthetic */ SettingSpec.Builder setFeatureName(String str) {
        if (str == null) {
            throw new NullPointerException("Null featureName");
        }
        this.b = str;
        return this;
    }

    @Override // com.google.android.libraries.wear.protogen.SettingSpec.Builder
    public final /* synthetic */ SettingSpec.Builder setFromBytesConverter(SettingSpec.FromBytesConverter fromBytesConverter) {
        this.h = fromBytesConverter;
        return this;
    }

    @Override // com.google.android.libraries.wear.protogen.SettingSpec.Builder
    public final /* synthetic */ SettingSpec.Builder setName(String str) {
        if (str == null) {
            throw new NullPointerException("Null name");
        }
        this.a = str;
        return this;
    }

    @Override // com.google.android.libraries.wear.protogen.SettingSpec.Builder
    public final /* synthetic */ SettingSpec.Builder setPayloadType(Class cls) {
        if (cls == null) {
            throw new NullPointerException("Null payloadType");
        }
        this.c = cls;
        return this;
    }

    @Override // com.google.android.libraries.wear.protogen.SettingSpec.Builder
    public final /* synthetic */ SettingSpec.Builder setReaders(App[] appArr) {
        this.d = ImmutableList.copyOf(appArr);
        return this;
    }

    @Override // com.google.android.libraries.wear.protogen.SettingSpec.Builder
    public final /* synthetic */ SettingSpec.Builder setToBytesConverter(f98 f98Var) {
        this.g = f98Var;
        return this;
    }

    @Override // com.google.android.libraries.wear.protogen.SettingSpec.Builder
    public final /* synthetic */ SettingSpec.Builder setWriters(App[] appArr) {
        this.e = ImmutableList.copyOf(appArr);
        return this;
    }
}
