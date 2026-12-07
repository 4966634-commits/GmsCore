package com.oplus.aiunit.vision;

import android.content.Context;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.ocs.base.common.api.Api;
import com.oplus.ocs.base.common.api.OplusApi;
import com.oplus.ocs.base.internal.ClientSettings;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 \u00102\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00000\u0001:\u0001\fB\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\r\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b\u000e\u0010\rR\u0014\u0010\b\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\f\u0010\u000f¨\u0006\u0011"}, d2 = {"Lcom/oplus/aiunit/vision/eed;", "Lcom/oplus/ocs/base/common/api/OplusApi;", "Lcom/oplus/ocs/base/common/api/Api$ApiOptions$NoOptions;", "Landroid/content/Context;", "context", "", "authSwitchOn", "", "versionCode", "<init>", "(Landroid/content/Context;ZI)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "()V", "b", "I", "Companion", "aiunit.sdk.toolkits_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class eed extends OplusApi<Api.ApiOptions.NoOptions, eed> {

    @NotNull
    public static final Api<Api.ApiOptions.NoOptions> b = new Api<>("OcsClient.API", new fed(), new Api.ClientKey());

    /* renamed from: a, reason: from kotlin metadata */
    public final int versionCode;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eed(@NotNull Context context, boolean z, int i) {
        super(context, b, (Api.ApiOptions) null, new ClientSettings(context.getPackageName(), i, new ArrayList()), z);
        Intrinsics.checkNotNullParameter(context, "context");
        this.versionCode = i;
    }

    public final void a() {
        addThis2Cache();
    }

    public final void b() {
        releaseClientKey();
    }
}
