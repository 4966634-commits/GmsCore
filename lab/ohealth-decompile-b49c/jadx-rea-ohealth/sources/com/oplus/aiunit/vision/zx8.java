package com.oplus.aiunit.vision;

import android.content.Intent;
import android.text.TextUtils;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 1)
@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\r\u001a\u0004\u0018\u00010\f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\r\u0010\u000eJ\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0010\u0010\u0011¨\u0006\u0012"}, d2 = {"Lcom/oplus/aiunit/vision/zx8;", "", "<init>", "()V", "Landroid/content/Intent;", "intent", "", "b", "(Landroid/content/Intent;)J", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Intent;)Z", "", "d", "(Landroid/content/Intent;)Ljava/lang/String;", "", "c", "(Landroid/content/Intent;)Ljava/lang/Integer;", "sunshine_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes11.dex */
public final class zx8 {

    @NotNull
    public static final zx8 a = new zx8();

    public final boolean a(@Nullable Intent intent) {
        if (intent != null) {
            return intent.getBooleanExtra("is_natural", true);
        }
        return true;
    }

    public final long b(@Nullable Intent intent) {
        if (intent == null) {
            return 0L;
        }
        long longExtra = intent.hasExtra("jump_date") ? intent.getLongExtra("jump_date", 0L) : 0L;
        String stringExtra = intent.getStringExtra("date");
        if (TextUtils.isEmpty(stringExtra)) {
            return longExtra;
        }
        Intrinsics.checkNotNull(stringExtra);
        return stringExtra.length() > 8 ? Long.parseLong(stringExtra) : i55.d(stringExtra);
    }

    @Nullable
    public final Integer c(@Nullable Intent intent) {
        if (intent == null) {
            return null;
        }
        String stringExtra = intent.getStringExtra("tab");
        if (stringExtra == null) {
            stringExtra = intent.getStringExtra("tab");
        }
        if (stringExtra != null) {
            return StringsKt.toIntOrNull(stringExtra);
        }
        return null;
    }

    @Nullable
    public final String d(@Nullable Intent intent) {
        if (intent != null) {
            return intent.getStringExtra("wisdom_card_type");
        }
        return null;
    }
}
