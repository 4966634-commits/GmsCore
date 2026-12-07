package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.nearx.track.internal.common.DataType;
import com.oplus.nearx.track.internal.remoteconfig.RemoteGlobalConfigManager;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\u000b\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/xrn;", "", "<init>", "()V", "", "dataType", "Lcom/oplus/aiunit/vision/nv9;", "remoteConfigManager", "", "b", "(ILcom/oplus/aiunit/vision/nv9;)Ljava/lang/String;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(I)Ljava/lang/String;", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class xrn {
    public static final xrn a = new xrn();

    @NotNull
    public final String a(int dataType) {
        return dataType == DataType.BIZ.getDataType() ? RemoteGlobalConfigManager.g.d() : dataType == DataType.TECH.getDataType() ? RemoteGlobalConfigManager.g.g() : "";
    }

    @NotNull
    public final String b(int dataType, @NotNull nv9 remoteConfigManager) {
        Intrinsics.checkParameterIsNotNull(remoteConfigManager, "remoteConfigManager");
        return dataType == DataType.BIZ.getDataType() ? remoteConfigManager.j() : dataType == DataType.TECH.getDataType() ? remoteConfigManager.d() : "";
    }
}
