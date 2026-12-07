package com.heytap.health.cervical_vertebra.widget;

import android.content.Context;
import com.heytap.sporthealth.blib.weiget.player.JMediaController;
import com.oplus.aiunit.vision.qxn;
import com.oplus.aiunit.vision.xt7;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u000f\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\rJ\u000f\u0010\u000e\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, d2 = {"Lcom/heytap/health/cervical_vertebra/widget/CervicalSpineMediaController;", "Lcom/heytap/sporthealth/blib/weiget/player/JMediaController;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "", "isShowing", "()Z", "", "timeout", "", "c", "(I)V", "n", "()V", "cervical_vertebra_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes8.dex */
public final class CervicalSpineMediaController extends JMediaController {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CervicalSpineMediaController(@NotNull Context context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.heytap.sporthealth.blib.weiget.player.JMediaController, com.heytap.sporthealth.blib.weiget.IJmediaController
    public void c(int timeout) {
        super.c(0);
    }

    @Override // com.heytap.sporthealth.blib.weiget.player.JMediaController, com.heytap.sporthealth.blib.weiget.IJmediaController
    public boolean isShowing() {
        return false;
    }

    @Override // com.heytap.sporthealth.blib.weiget.player.JMediaController
    public void n() {
        qxn.d(xt7.h(this));
    }
}
