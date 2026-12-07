package com.oplus.aiunit.vision;

import android.content.Context;
import android.os.IInterface;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\nB\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\n\u0010\tJ\u000f\u0010\u000b\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, d2 = {"Lcom/oplus/aiunit/vision/bz9;", "Lcom/oplus/aiunit/vision/vo9;", "Landroid/os/IInterface;", "<init>", "()V", "Landroid/content/Context;", "context", "", "b", "(Landroid/content/Context;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "c", "()Landroid/os/IInterface;", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public final class bz9 implements vo9<IInterface> {

    @StabilityInferred(parameters = 1)
    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/oplus/aiunit/vision/bz9$a;", "Lcom/oplus/aiunit/vision/l46;", "<init>", "()V", "Lcom/oplus/aiunit/vision/m6a;", "bean", "", "d", "(Lcom/oplus/aiunit/vision/m6a;)Z", "settings_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a implements l46 {
        @Override // com.oplus.aiunit.vision.l46, com.oplus.aiunit.vision.ze1
        @NotNull
        public Class<m6a> a() {
            return super.a();
        }

        @Override // com.oplus.aiunit.vision.n41
        /* renamed from: d, reason: merged with bridge method [inline-methods] */
        public boolean c(@NotNull m6a bean) {
            Intrinsics.checkNotNullParameter(bean, "bean");
            return bean.M();
        }
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void a(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        gp4.a("IWatchUnBinManager", "onDestroy");
        az9.i.f();
    }

    @Override // com.oplus.aiunit.vision.vo9
    public void b(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        gp4.a("IWatchUnBinManager", "onCreate");
        az9.i.c();
    }

    @Override // com.oplus.aiunit.vision.vo9
    @NotNull
    public IInterface c() {
        Intrinsics.checkNotNull(null);
        return null;
    }
}
