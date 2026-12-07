package com.heytap.nearx.cloudconfig.datasource;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.media3.exoplayer.upstream.CmcdData;
import com.tencent.mmkv.MMKV;
import java.io.File;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\u000b\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\t¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0012\u001a\u00020\u00112\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u0011¢\u0006\u0004\b\u0012\u0010\u0013J\u001d\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\r\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\u0015\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0019\u001a\u0004\u0018\u00010\u0018¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001c\u001a\u00020\u000e2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0004¢\u0006\u0004\b\u001c\u0010\u0007R\"\u0010\"\u001a\u00020\t8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\"\u0010(\u001a\u00020#8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000b\u0010$\u001a\u0004\b%\u0010&\"\u0004\b \u0010'R\u001b\u0010-\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010*\u001a\u0004\b+\u0010,R\u001d\u0010/\u001a\u0004\u0018\u00010\u00188BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b.\u0010*\u001a\u0004\b.\u0010\u001a¨\u00060"}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/DirConfigSp;", "", "Landroid/content/Context;", "context", "", "spkey", "<init>", "(Landroid/content/Context;Ljava/lang/String;)V", "key", "", "defaultValue", "b", "(Ljava/lang/String;Z)Z", "value", "", CmcdData.STREAMING_FORMAT_HLS, "(Ljava/lang/String;Z)V", "", "c", "(Ljava/lang/String;I)I", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;I)V", "j", "(Ljava/lang/String;)V", "Ljava/io/File;", "f", "()Ljava/io/File;", "name", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Z", "g", "()Z", "setKv", "(Z)V", "isKv", "Lcom/tencent/mmkv/MMKV;", "Lcom/tencent/mmkv/MMKV;", "getKv", "()Lcom/tencent/mmkv/MMKV;", "(Lcom/tencent/mmkv/MMKV;)V", "kv", "Landroid/content/SharedPreferences;", "Lkotlin/Lazy;", "e", "()Landroid/content/SharedPreferences;", "spConfig", "d", "sharedPreferenceDir", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class DirConfigSp {

    /* renamed from: a, reason: from kotlin metadata */
    public boolean isKv;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public MMKV kv;

    /* renamed from: c, reason: from kotlin metadata */
    public final Lazy spConfig;

    /* renamed from: d, reason: from kotlin metadata */
    public final Lazy sharedPreferenceDir;

    public DirConfigSp(@NotNull final Context context, @NotNull final String spkey) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(spkey, "spkey");
        this.spConfig = LazyKt.lazy(new Function0<SharedPreferences>() { // from class: com.heytap.nearx.cloudconfig.datasource.DirConfigSp$spConfig$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final SharedPreferences invoke() {
                return context.getSharedPreferences(spkey, 0);
            }
        });
        this.isKv = false;
        this.sharedPreferenceDir = LazyKt.lazy(new Function0<File>() { // from class: com.heytap.nearx.cloudconfig.datasource.DirConfigSp$sharedPreferenceDir$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final File invoke() {
                if (!this.this$0.getIsKv()) {
                    return new File(context.getDataDir(), "shared_prefs");
                }
                StringBuilder sb = new StringBuilder();
                File dataDir = context.getDataDir();
                Intrinsics.checkExpressionValueIsNotNull(dataDir, "context.dataDir");
                sb.append(dataDir.getPath());
                sb.append(File.separator);
                sb.append("files");
                return new File(sb.toString(), "mmkv");
            }
        });
    }

    public final void a(@NotNull Context context, @NotNull String name) {
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(name, "name");
        if (!this.isKv) {
            SharedPreferences.Editor editorEdit = context.getSharedPreferences(name, 0).edit();
            editorEdit.clear();
            editorEdit.commit();
        } else {
            MMKV mmkv = this.kv;
            if (mmkv == null) {
                Intrinsics.throwUninitializedPropertyAccessException("kv");
            }
            mmkv.b();
        }
    }

    public final boolean b(@NotNull String key, boolean defaultValue) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        if (!this.isKv) {
            return e().getBoolean(key, defaultValue);
        }
        MMKV mmkv = this.kv;
        if (mmkv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("kv");
        }
        return mmkv.getBoolean(key, defaultValue);
    }

    public final int c(@NotNull String key, int defaultValue) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        if (!this.isKv) {
            return e().getInt(key, defaultValue);
        }
        MMKV mmkv = this.kv;
        if (mmkv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("kv");
        }
        return mmkv.getInt(key, defaultValue);
    }

    public final File d() {
        return (File) this.sharedPreferenceDir.getValue();
    }

    public final SharedPreferences e() {
        return (SharedPreferences) this.spConfig.getValue();
    }

    @Nullable
    public final File f() {
        return d();
    }

    /* renamed from: g, reason: from getter */
    public final boolean getIsKv() {
        return this.isKv;
    }

    public final void h(@NotNull String key, boolean value) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        if (!this.isKv) {
            e().edit().putBoolean(key, value).apply();
            return;
        }
        MMKV mmkv = this.kv;
        if (mmkv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("kv");
        }
        mmkv.putBoolean(key, value);
    }

    public final void i(@NotNull String key, int value) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        if (!this.isKv) {
            e().edit().putInt(key, value).apply();
            return;
        }
        MMKV mmkv = this.kv;
        if (mmkv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("kv");
        }
        mmkv.putInt(key, value);
    }

    public final void j(@NotNull String key) {
        Intrinsics.checkParameterIsNotNull(key, "key");
        if (!this.isKv) {
            e().edit().remove(key).apply();
            return;
        }
        MMKV mmkv = this.kv;
        if (mmkv == null) {
            Intrinsics.throwUninitializedPropertyAccessException("kv");
        }
        mmkv.remove(key);
    }
}
