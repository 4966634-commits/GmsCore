package com.oplus.aiunit.vision;

import android.util.LruCache;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.pair.seeker.IDeviceEvent;
import com.heytap.health.watchface.provider.nfc.BaseNfcShareAction;
import com.heytap.health.watchface.provider.nfc.TemplateNfcShareAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000#\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\b\u0004*\u0001\f\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u0004\u0018\u00010\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\n\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\n\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\r¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/usc;", "", "<init>", "()V", "", IDeviceEvent.FLAG_MAC, "model", "Lcom/heytap/health/watchface/provider/nfc/BaseNfcShareAction;", "b", "(Ljava/lang/String;Ljava/lang/String;)Lcom/heytap/health/watchface/provider/nfc/BaseNfcShareAction;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;)Lcom/heytap/health/watchface/provider/nfc/BaseNfcShareAction;", "com/oplus/aiunit/vision/usc$a", "Lcom/oplus/aiunit/vision/usc$a;", "cache", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nNfcShareActionFactory.kt\nKotlin\n*S Kotlin\n*F\n+ 1 NfcShareActionFactory.kt\ncom/heytap/health/watchface/provider/nfc/NfcShareActionFactory\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,25:1\n1#2:26\n*E\n"})
/* loaded from: classes2.dex */
public final class usc {

    @NotNull
    public static final usc a = new usc();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final a cache = new a();
    public static final int c = 8;

    @Metadata(d1 = {"\u0000\u0013\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000*\u0001\u0000\b\n\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001¨\u0006\u0004"}, d2 = {"com/oplus/aiunit/vision/usc$a", "Landroid/util/LruCache;", "", "Lcom/heytap/health/watchface/provider/nfc/BaseNfcShareAction;", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends LruCache<String, BaseNfcShareAction> {
        public a() {
            super(2);
        }
    }

    public final BaseNfcShareAction a(String model) {
        return new TemplateNfcShareAction();
    }

    @Nullable
    public final BaseNfcShareAction b(@NotNull String mac, @NotNull String model) {
        Intrinsics.checkNotNullParameter(mac, "mac");
        Intrinsics.checkNotNullParameter(model, "model");
        a aVar = cache;
        BaseNfcShareAction baseNfcShareAction = aVar.get(mac);
        if (baseNfcShareAction != null) {
            return baseNfcShareAction;
        }
        BaseNfcShareAction baseNfcShareActionA = a(model);
        aVar.put(mac, baseNfcShareActionA);
        return baseNfcShareActionA;
    }
}
