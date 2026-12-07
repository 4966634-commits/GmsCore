package com.heytap.health.devicemanager.processor.bean;

import androidx.annotation.Keep;
import androidx.health.connect.client.records.Vo2MaxRecord;
import com.heytap.accessory.constant.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
@Metadata(d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\u0004\b\f\u0010\rJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0017\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0006HÆ\u0003J\u0011\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\bHÆ\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u000b0\bHÆ\u0003JI\u0010\u001b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b2\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\bHÆ\u0001J\u0013\u0010\u001c\u001a\u00020\u001d2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u001f\u001a\u00020 HÖ\u0001J\t\u0010!\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014¨\u0006\""}, d2 = {"Lcom/heytap/health/devicemanager/processor/bean/ResBean;", "", "defaultId", "", "model", Constants.EXTRA_PARAMS, "Lcom/heytap/health/devicemanager/processor/bean/Params;", "faceList", "", "Lcom/heytap/health/devicemanager/processor/bean/FaceRes;", "res", "Lcom/heytap/health/devicemanager/processor/bean/Res;", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/heytap/health/devicemanager/processor/bean/Params;Ljava/util/List;Ljava/util/List;)V", "getDefaultId", "()Ljava/lang/String;", "getModel", "getParams", "()Lcom/heytap/health/devicemanager/processor/bean/Params;", "getFaceList", "()Ljava/util/List;", "getRes", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", Vo2MaxRecord.MeasurementMethod.OTHER, "hashCode", "", "toString", "device_manager_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final /* data */ class ResBean {

    @NotNull
    private final String defaultId;

    @Nullable
    private final List<FaceRes> faceList;

    @NotNull
    private final String model;

    @NotNull
    private final Params params;

    @NotNull
    private final List<Res> res;

    public ResBean(@NotNull String defaultId, @NotNull String model, @NotNull Params params, @Nullable List<FaceRes> list, @NotNull List<Res> res) {
        Intrinsics.checkNotNullParameter(defaultId, "defaultId");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(res, "res");
        this.defaultId = defaultId;
        this.model = model;
        this.params = params;
        this.faceList = list;
        this.res = res;
    }

    public static /* synthetic */ ResBean copy$default(ResBean resBean, String str, String str2, Params params, List list, List list2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = resBean.defaultId;
        }
        if ((i & 2) != 0) {
            str2 = resBean.model;
        }
        if ((i & 4) != 0) {
            params = resBean.params;
        }
        if ((i & 8) != 0) {
            list = resBean.faceList;
        }
        if ((i & 16) != 0) {
            list2 = resBean.res;
        }
        List list3 = list2;
        Params params2 = params;
        return resBean.copy(str, str2, params2, list, list3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getDefaultId() {
        return this.defaultId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getModel() {
        return this.model;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final Params getParams() {
        return this.params;
    }

    @Nullable
    public final List<FaceRes> component4() {
        return this.faceList;
    }

    @NotNull
    public final List<Res> component5() {
        return this.res;
    }

    @NotNull
    public final ResBean copy(@NotNull String defaultId, @NotNull String model, @NotNull Params params, @Nullable List<FaceRes> faceList, @NotNull List<Res> res) {
        Intrinsics.checkNotNullParameter(defaultId, "defaultId");
        Intrinsics.checkNotNullParameter(model, "model");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(res, "res");
        return new ResBean(defaultId, model, params, faceList, res);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResBean)) {
            return false;
        }
        ResBean resBean = (ResBean) other;
        return Intrinsics.areEqual(this.defaultId, resBean.defaultId) && Intrinsics.areEqual(this.model, resBean.model) && Intrinsics.areEqual(this.params, resBean.params) && Intrinsics.areEqual(this.faceList, resBean.faceList) && Intrinsics.areEqual(this.res, resBean.res);
    }

    @NotNull
    public final String getDefaultId() {
        return this.defaultId;
    }

    @Nullable
    public final List<FaceRes> getFaceList() {
        return this.faceList;
    }

    @NotNull
    public final String getModel() {
        return this.model;
    }

    @NotNull
    public final Params getParams() {
        return this.params;
    }

    @NotNull
    public final List<Res> getRes() {
        return this.res;
    }

    public int hashCode() {
        int iHashCode = ((((this.defaultId.hashCode() * 31) + this.model.hashCode()) * 31) + this.params.hashCode()) * 31;
        List<FaceRes> list = this.faceList;
        return ((iHashCode + (list == null ? 0 : list.hashCode())) * 31) + this.res.hashCode();
    }

    @NotNull
    public String toString() {
        return "ResBean(defaultId=" + this.defaultId + ", model=" + this.model + ", params=" + this.params + ", faceList=" + this.faceList + ", res=" + this.res + ")";
    }
}
