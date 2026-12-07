package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.oplus.nearx.track.internal.storage.sp.MultiProcessSharedPreferences;
import kotlin.Metadata;
import kotlin.TypeCastException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J!\u0010\u000b\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00042\b\u0010\t\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000e\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0011\u001a\u00020\n2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u0011\u0010\u0012J#\u0010\u0014\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u00042\b\u0010\u0013\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0017\u001a\u00020\u00162\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u001f\u0010\u0019\u001a\u00020\r2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u001f\u0010\u001b\u001a\u00020\u00102\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\u0013\u001a\u00020\u0010H\u0016¢\u0006\u0004\b\u001b\u0010\u001cR\u0014\u0010\u001f\u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u001eR\u0014\u0010\"\u001a\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010!¨\u0006#"}, d2 = {"Lcom/oplus/aiunit/vision/b0f;", "Lcom/oplus/aiunit/vision/lw9;", "Landroid/content/Context;", "context", "", "fileName", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "key", "value", "", "c", "(Ljava/lang/String;Ljava/lang/String;)V", "", "b", "(Ljava/lang/String;J)V", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;Z)V", "def", "getString", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;", "", "getInt", "(Ljava/lang/String;I)I", "getLong", "(Ljava/lang/String;J)J", "getBoolean", "(Ljava/lang/String;Z)Z", "Lcom/oplus/nearx/track/internal/storage/sp/MultiProcessSharedPreferences;", "Lcom/oplus/nearx/track/internal/storage/sp/MultiProcessSharedPreferences;", "sharedPreference", "Landroid/content/SharedPreferences$Editor;", "Landroid/content/SharedPreferences$Editor;", "editor", "core-statistics_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes12.dex */
public final class b0f implements lw9 {

    /* renamed from: a, reason: from kotlin metadata */
    public final MultiProcessSharedPreferences sharedPreference;

    /* renamed from: b, reason: from kotlin metadata */
    public final SharedPreferences.Editor editor;

    public b0f(@NotNull Context context, @NotNull String fileName) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(fileName, "fileName");
        SharedPreferences sharedPreferencesB = MultiProcessSharedPreferences.INSTANCE.b(context, fileName, 0);
        if (sharedPreferencesB == null) {
            throw new TypeCastException("null cannot be cast to non-null type com.oplus.nearx.track.internal.storage.sp.MultiProcessSharedPreferences");
        }
        MultiProcessSharedPreferences multiProcessSharedPreferences = (MultiProcessSharedPreferences) sharedPreferencesB;
        this.sharedPreference = multiProcessSharedPreferences;
        this.editor = multiProcessSharedPreferences.edit();
    }

    @Override // com.oplus.aiunit.vision.lw9
    public void a(@NotNull String key, boolean value) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        this.editor.putBoolean(key, value).apply();
    }

    @Override // com.oplus.aiunit.vision.lw9
    public void b(@NotNull String key, long value) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        this.editor.putLong(key, value).apply();
    }

    @Override // com.oplus.aiunit.vision.lw9
    public void c(@NotNull String key, @Nullable String value) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        this.editor.putString(key, value).apply();
    }

    @Override // com.oplus.aiunit.vision.lw9
    public boolean getBoolean(@NotNull String key, boolean def) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        return this.sharedPreference.getBoolean(key, def);
    }

    @Override // com.oplus.aiunit.vision.lw9
    public int getInt(@NotNull String key, int def) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        return this.sharedPreference.getInt(key, def);
    }

    @Override // com.oplus.aiunit.vision.lw9
    public long getLong(@NotNull String key, long def) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        return this.sharedPreference.getLong(key, def);
    }

    @Override // com.oplus.aiunit.vision.lw9
    @Nullable
    public String getString(@NotNull String key, @Nullable String def) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        return this.sharedPreference.getString(key, def);
    }
}
