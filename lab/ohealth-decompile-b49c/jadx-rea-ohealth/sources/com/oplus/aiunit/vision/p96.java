package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.SharedPreferences;
import androidx.media3.exoplayer.upstream.CmcdData;
import java.io.File;
import kotlin.Lazy;
import kotlin.Metadata;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00182\u00020\u0001:\u0001\u000bJ\u001d\u0010\u0005\u001a\u00020\u0004*\u00020\u00022\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\r\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0007H\u0000¢\u0006\u0004\b\n\u0010\tR\u0014\u0010\r\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\fR\u0014\u0010\u000f\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\fR\u0014\u0010\u0011\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\fR\u0016\u0010\u0014\u001a\u00020\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u001b\u0010\u001a\u001a\u00020\u00158BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0017\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010!\u001a\u00020\u001b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u0017\u001a\u0004\b \u0010\u001eR\u0014\u0010$\u001a\u00020\"8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010#¨\u0006%"}, d2 = {"Lcom/oplus/aiunit/vision/p96;", "", "", "tag", "", "k", "(Ljava/lang/String;Ljava/lang/String;)V", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "()I", CmcdData.OBJECT_TYPE_MANIFEST, CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Ljava/lang/String;", "configDirName", "b", "conditionDirName", "c", "sharePreferenceKey", "d", "I", "networkChangeState", "Landroid/content/SharedPreferences;", "e", "Lkotlin/Lazy;", "j", "()Landroid/content/SharedPreferences;", "spConfig", "Ljava/io/File;", "f", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/io/File;", "configDir", "g", "conditionDir", "Landroid/content/Context;", "Landroid/content/Context;", "context", "com.oplus.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes10.dex */
public final class p96 {

    /* renamed from: a, reason: from kotlin metadata */
    public final String configDirName;

    /* renamed from: b, reason: from kotlin metadata */
    public final String conditionDirName;

    /* renamed from: c, reason: from kotlin metadata */
    public final String sharePreferenceKey;

    /* renamed from: d, reason: from kotlin metadata */
    public int networkChangeState;

    /* renamed from: e, reason: from kotlin metadata */
    public final Lazy spConfig;

    /* renamed from: f, reason: from kotlin metadata */
    public final Lazy configDir;

    /* renamed from: g, reason: from kotlin metadata */
    public final Lazy conditionDir;

    /* renamed from: h, reason: from kotlin metadata */
    public final Context context;
    public static final Regex i = new Regex("^Nearx_[A-Za-z0-9_-]+@\\d+$");

    public static /* synthetic */ void l(p96 p96Var, String str, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str2 = "DirData";
        }
        p96Var.k(str, str2);
    }

    public final File g() {
        return (File) this.conditionDir.getValue();
    }

    public final File h() {
        return (File) this.configDir.getValue();
    }

    /* renamed from: i, reason: from getter */
    public final int getNetworkChangeState() {
        return this.networkChangeState;
    }

    public final SharedPreferences j() {
        return (SharedPreferences) this.spConfig.getValue();
    }

    public final void k(@NotNull String str, String str2) {
    }

    public final int m() {
        return j().getInt("ProductVersion", 0);
    }
}
