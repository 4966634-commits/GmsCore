package com.oplus.aiunit.vision;

import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0007\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bJ!\u0010\f\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ#\u0010\u000e\u001a\u0004\u0018\u00010\u00042\u0006\u0010\t\u001a\u00020\u00042\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0010\u0010\b¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/spp;", "", "<init>", "()V", "", "providerId", "", "b", "(I)Z", "rawProviderId", "", "nameId", "d", "(ILjava/lang/String;)I", "c", "(ILjava/lang/String;)Ljava/lang/Integer;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class spp {

    @NotNull
    public static final spp a = new spp();

    public static /* synthetic */ int e(spp sppVar, int i, String str, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            str = null;
        }
        return sppVar.d(i, str);
    }

    public final boolean a(int rawProviderId) {
        return rawProviderId == 0;
    }

    public final boolean b(int providerId) {
        return providerId == 0;
    }

    @Nullable
    public final Integer c(int rawProviderId, @Nullable String nameId) {
        int iD = d(rawProviderId, nameId);
        if (iD == 0) {
            return null;
        }
        return Integer.valueOf(iD);
    }

    public final int d(int rawProviderId, @Nullable String nameId) {
        if (rawProviderId <= 0 || a(rawProviderId)) {
            return 0;
        }
        return rawProviderId;
    }
}
