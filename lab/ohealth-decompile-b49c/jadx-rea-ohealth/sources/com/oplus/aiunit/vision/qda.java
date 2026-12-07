package com.oplus.aiunit.vision;

import android.content.Intent;
import android.net.Uri;
import androidx.media3.exoplayer.upstream.CmcdData;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\b\u0000\u0018\u00002\u00020\u0001B#\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u000b\u0010\r\u001a\u0004\b\t\u0010\u000e¨\u0006\u000f"}, d2 = {"Lcom/oplus/aiunit/vision/qda;", "", "", "Landroid/content/Intent;", "intents", "Landroid/net/Uri;", "imageUri", "<init>", "([Landroid/content/Intent;Landroid/net/Uri;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "[Landroid/content/Intent;", "b", "()[Landroid/content/Intent;", "Landroid/net/Uri;", "()Landroid/net/Uri;", "lib_webext_release"}, k = 1, mv = {1, 8, 0}, xi = 48)
/* loaded from: classes7.dex */
public final class qda {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Intent[] intents;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public final Uri imageUri;

    public qda(@NotNull Intent[] intents, @Nullable Uri uri) {
        Intrinsics.checkNotNullParameter(intents, "intents");
        this.intents = intents;
        this.imageUri = uri;
    }

    @Nullable
    /* renamed from: a, reason: from getter */
    public final Uri getImageUri() {
        return this.imageUri;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Intent[] getIntents() {
        return this.intents;
    }

    public /* synthetic */ qda(Intent[] intentArr, Uri uri, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this((i & 1) != 0 ? new Intent[0] : intentArr, (i & 2) != 0 ? null : uri);
    }
}
