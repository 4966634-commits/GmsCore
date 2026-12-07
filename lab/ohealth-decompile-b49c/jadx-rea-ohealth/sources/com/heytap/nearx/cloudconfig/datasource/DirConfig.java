package com.heytap.nearx.cloudconfig.datasource;

import android.content.Context;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.nearx.cloudconfig.Env;
import com.oplus.aiunit.vision.ConfigData;
import com.oplus.aiunit.vision.MatchConditions;
import com.oplus.aiunit.vision.b2b;
import com.oplus.aiunit.vision.iao;
import com.oplus.aiunit.vision.n2b;
import com.oplus.aiunit.vision.ur9;
import com.oplus.aiunit.vision.yze;
import java.io.File;
import java.io.FileFilter;
import java.io.FilenameFilter;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt;
import kotlin.io.FilesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.serialization.json.internal.AbstractJsonLexerKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b(\n\u0002\u0010 \n\u0002\b\u0017\n\u0002\u0018\u0002\n\u0002\b\u0018\u0018\u0000 h2\u00020\u0001:\u0001FB_\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0006\u0012\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0014\u0010\u0015J+\u0010\u001a\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00160\u00192\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ-\u0010!\u001a\u00020 2\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001c2\u0006\u0010\u001f\u001a\u00020\u0013H\u0002¢\u0006\u0004\b!\u0010\"J\u001f\u0010%\u001a\u00020 2\u0006\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u0013H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010'\u001a\u00020 2\u0006\u0010\u001f\u001a\u00020\u0013H\u0002¢\u0006\u0004\b'\u0010(J\u001d\u0010*\u001a\u00020 *\u00020\u00062\b\b\u0002\u0010)\u001a\u00020\u0006H\u0002¢\u0006\u0004\b*\u0010+J\r\u0010,\u001a\u00020\r¢\u0006\u0004\b,\u0010-J\u0015\u0010/\u001a\u00020 2\u0006\u0010.\u001a\u00020\u0016¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u0016¢\u0006\u0004\b1\u00102J\r\u00103\u001a\u00020\r¢\u0006\u0004\b3\u0010-J\u001f\u00106\u001a\u00020\r2\u0006\u00104\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u0016H\u0000¢\u0006\u0004\b6\u00107J\u001f\u00108\u001a\u00020 2\u0006\u00104\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u0016H\u0000¢\u0006\u0004\b8\u00109J\u0017\u0010;\u001a\u00020 2\u0006\u0010:\u001a\u00020\u0016H\u0000¢\u0006\u0004\b;\u00100J\u000f\u0010<\u001a\u00020\u0016H\u0000¢\u0006\u0004\b<\u00102J\u001f\u0010>\u001a\u00020 2\u0006\u00104\u001a\u00020\u00062\u0006\u0010=\u001a\u00020\u0016H\u0000¢\u0006\u0004\b>\u00109J!\u0010@\u001a\u00020\u00162\u0006\u00104\u001a\u00020\u00062\b\b\u0002\u0010?\u001a\u00020\u0016H\u0000¢\u0006\u0004\b@\u0010AJ\u000f\u0010B\u001a\u00020\u0016H\u0000¢\u0006\u0004\bB\u00102J'\u0010C\u001a\u00020 2\u0006\u00104\u001a\u00020\u00062\u0006\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u0013H\u0000¢\u0006\u0004\bC\u0010DJ/\u0010F\u001a\u00020\u00062\u0006\u00104\u001a\u00020\u00062\u0006\u00105\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00162\u0006\u0010E\u001a\u00020\u0006H\u0016¢\u0006\u0004\bF\u0010GJ\u001b\u0010J\u001a\b\u0012\u0004\u0012\u00020\u001d0I2\u0006\u0010H\u001a\u00020\u0013¢\u0006\u0004\bJ\u0010KJ\u0013\u0010L\u001a\b\u0012\u0004\u0012\u00020\u001d0I¢\u0006\u0004\bL\u0010MJ\r\u0010N\u001a\u00020 ¢\u0006\u0004\bN\u0010OR\u0016\u0010Q\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bF\u0010PR\u0016\u0010S\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bR\u0010PR\u0014\u0010U\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bT\u0010PR\u0016\u0010W\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bV\u0010PR\u0016\u0010Y\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010PR\u0016\u0010[\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bZ\u0010LR\"\u0010`\u001a\u00020\u00138\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\\\u0010]\u001a\u0004\b^\u0010\u0015\"\u0004\b_\u0010(R\u0016\u0010d\u001a\u00020a8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bb\u0010cR\u001d\u0010g\u001a\u0004\u0018\u00010\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bC\u0010e\u001a\u0004\bf\u0010\u0015R\u001b\u0010i\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bN\u0010e\u001a\u0004\bh\u0010\u0015R\u001b\u0010k\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010e\u001a\u0004\bj\u0010\u0015R\u001b\u0010m\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b@\u0010e\u001a\u0004\bl\u0010\u0015R\u001b\u0010H\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bn\u0010e\u001a\u0004\bo\u0010\u0015R\u001b\u0010q\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010e\u001a\u0004\bp\u0010\u0015R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b%\u0010rR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b'\u0010s\u001a\u0004\bt\u0010uR\u0016\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bB\u0010vR\u0014\u0010\u000e\u001a\u00020\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bj\u0010wR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b^\u0010s\u001a\u0004\bx\u0010u¨\u0006y"}, d2 = {"Lcom/heytap/nearx/cloudconfig/datasource/DirConfig;", "Lcom/oplus/aiunit/vision/ur9;", "Landroid/content/Context;", "context", "Lcom/heytap/nearx/cloudconfig/Env;", "env", "", "productId", "configRootDir", "Lcom/oplus/aiunit/vision/mab;", "matchConditions", "Lcom/oplus/aiunit/vision/n2b;", "logger", "", "networkChangeUpdateSwitch", "processName", "matchConditiones", "<init>", "(Landroid/content/Context;Lcom/heytap/nearx/cloudconfig/Env;Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/mab;Lcom/oplus/aiunit/vision/n2b;ZLjava/lang/String;Lcom/oplus/aiunit/vision/mab;)V", "Ljava/io/File;", "n", "()Ljava/io/File;", "", "type", DBTableConstants.BreathRateTable.CONFIG, "Lkotlin/Pair;", "k", "(ILjava/io/File;)Lkotlin/Pair;", "", "Lcom/oplus/aiunit/vision/hr3;", "configList", "file", "", "H", "(ILjava/util/List;Ljava/io/File;)V", "configType", "configFile", "o", "(ILjava/io/File;)V", TtmlNode.TAG_P, "(Ljava/io/File;)V", "tag", "B", "(Ljava/lang/String;Ljava/lang/String;)V", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "()Z", "code", ExifInterface.LONGITUDE_EAST, "(I)V", "x", "()I", "w", "configId", "configVersion", "y", "(Ljava/lang/String;I)Z", "z", "(Ljava/lang/String;I)V", "productMaxVersion", "G", "D", "versionCode", UserInfo.SEX_FEMALE, "defaultVersion", CmcdData.STREAM_TYPE_LIVE, "(Ljava/lang/String;I)I", "q", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;ILjava/io/File;)V", "endfix", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Ljava/lang/String;IILjava/lang/String;)Ljava/lang/String;", "fileConfigDir", "", "J", "(Ljava/io/File;)Ljava/util/List;", "I", "()Ljava/util/List;", "j", "()V", "Ljava/lang/String;", "configDirName", "b", "conditionDirName", "c", "conditionDirNames", "d", "databasePrefix", "e", "sharePreferenceKey", "f", "networkChangeState", "g", "Ljava/io/File;", CmcdData.STREAMING_FORMAT_SS, "setConditionDires", "conditionDires", "Lcom/heytap/nearx/cloudconfig/datasource/DirConfigSp;", CmcdData.STREAMING_FORMAT_HLS, "Lcom/heytap/nearx/cloudconfig/datasource/DirConfigSp;", "dirSp", "Lkotlin/Lazy;", "getSharedPreferenceDir", "sharedPreferenceDir", "u", "configDir", "r", "conditionDir", "t", "conditionDirs", CmcdData.OBJECT_TYPE_MANIFEST, "v", "getTempConfigDir", "tempConfigDir", "Landroid/content/Context;", "Lcom/oplus/aiunit/vision/mab;", "getMatchConditions", "()Lcom/oplus/aiunit/vision/mab;", "Lcom/oplus/aiunit/vision/n2b;", "Z", "getMatchConditiones", "com.heytap.nearx.cloudconfig"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes8.dex */
public final class DirConfig implements ur9 {

    /* renamed from: a, reason: from kotlin metadata */
    public String configDirName;

    /* renamed from: b, reason: from kotlin metadata */
    public String conditionDirName;

    /* renamed from: c, reason: from kotlin metadata */
    public final String conditionDirNames;

    /* renamed from: d, reason: from kotlin metadata */
    public String databasePrefix;

    /* renamed from: e, reason: from kotlin metadata */
    public String sharePreferenceKey;

    /* renamed from: f, reason: from kotlin metadata */
    public int networkChangeState;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public File conditionDires;

    /* renamed from: h, reason: from kotlin metadata */
    public DirConfigSp dirSp;

    /* renamed from: i, reason: from kotlin metadata */
    public final Lazy sharedPreferenceDir;

    /* renamed from: j, reason: from kotlin metadata */
    public final Lazy configDir;

    /* renamed from: k, reason: from kotlin metadata */
    public final Lazy conditionDir;

    /* renamed from: l, reason: from kotlin metadata */
    public final Lazy conditionDirs;

    /* renamed from: m, reason: from kotlin metadata */
    public final Lazy fileConfigDir;

    /* renamed from: n, reason: from kotlin metadata */
    public final Lazy tempConfigDir;

    /* renamed from: o, reason: from kotlin metadata */
    public final Context context;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public final MatchConditions matchConditions;

    /* renamed from: q, reason: from kotlin metadata */
    public final n2b logger;

    /* renamed from: r, reason: from kotlin metadata */
    public final boolean networkChangeUpdateSwitch;

    /* renamed from: s, reason: from kotlin metadata */
    @Nullable
    public final MatchConditions matchConditiones;
    public static final Regex t = new Regex("^Nearx_[A-Za-z0-9_-]+@\\d+$");

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Ljava/io/File;", "kotlin.jvm.PlatformType", "name", "", "accept"}, k = 3, mv = {1, 1, 16})
    public static final class b implements FilenameFilter {
        public final /* synthetic */ String a;

        public b(String str) {
            this.a = str;
        }

        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String name) {
            Intrinsics.checkExpressionValueIsNotNull(name, "name");
            return new Regex("^Nearx_" + this.a + "@\\d+$").matches(name);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0016\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u00032\u000e\u0010\u0005\u001a\n \u0004*\u0004\u0018\u00010\u00060\u0006H\n¢\u0006\u0002\b\u0007"}, d2 = {"<anonymous>", "", "<anonymous parameter 0>", "Ljava/io/File;", "kotlin.jvm.PlatformType", "name", "", "accept"}, k = 3, mv = {1, 1, 16})
    public static final class c implements FilenameFilter {
        public c() {
        }

        @Override // java.io.FilenameFilter
        public final boolean accept(File file, String name) {
            Intrinsics.checkExpressionValueIsNotNull(name, "name");
            if (StringsKt.startsWith$default(name, "CloudConfig@Nearx_" + iao.i(DirConfig.this.configDirName) + '_', false, 2, (Object) null)) {
                if (!Intrinsics.areEqual(name, DirConfig.this.sharePreferenceKey + ".xml")) {
                    return true;
                }
            }
            return false;
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "file", "Ljava/io/File;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    public static final class d implements FileFilter {
        public static final d a = new d();

        @Override // java.io.FileFilter
        public final boolean accept(File file) {
            Intrinsics.checkExpressionValueIsNotNull(file, "file");
            String name = file.getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "file.name");
            return DirConfig.t.matches(name);
        }
    }

    @Metadata(bv = {1, 0, 3}, d1 = {"\u0000\u0010\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u00012\u000e\u0010\u0002\u001a\n \u0004*\u0004\u0018\u00010\u00030\u0003H\n¢\u0006\u0002\b\u0005"}, d2 = {"<anonymous>", "", "file", "Ljava/io/File;", "kotlin.jvm.PlatformType", "accept"}, k = 3, mv = {1, 1, 16})
    public static final class e implements FileFilter {
        public static final e a = new e();

        @Override // java.io.FileFilter
        public final boolean accept(File file) {
            Intrinsics.checkExpressionValueIsNotNull(file, "file");
            String name = file.getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "file.name");
            return DirConfig.t.matches(name);
        }
    }

    public DirConfig(@NotNull Context context, @NotNull Env env, @NotNull String productId, @NotNull final String configRootDir, @Nullable MatchConditions matchConditions, @Nullable n2b n2bVar, boolean z, @NotNull String processName, @Nullable MatchConditions matchConditions2) {
        String string;
        String string2;
        Intrinsics.checkParameterIsNotNull(context, "context");
        Intrinsics.checkParameterIsNotNull(env, "env");
        Intrinsics.checkParameterIsNotNull(productId, "productId");
        Intrinsics.checkParameterIsNotNull(configRootDir, "configRootDir");
        Intrinsics.checkParameterIsNotNull(processName, "processName");
        this.context = context;
        this.matchConditions = matchConditions;
        this.logger = n2bVar;
        this.networkChangeUpdateSwitch = z;
        this.matchConditiones = matchConditions2;
        StringBuilder sb = new StringBuilder();
        sb.append("Nearx");
        String strI = null;
        sb.append((matchConditions == null || (string2 = matchConditions.toString()) == null) ? null : iao.i(string2));
        this.conditionDirName = sb.toString();
        StringBuilder sb2 = new StringBuilder();
        sb2.append("Nearx");
        if (matchConditions2 != null && (string = matchConditions2.toString()) != null) {
            strI = iao.i(string);
        }
        sb2.append(strI);
        this.conditionDirNames = sb2.toString();
        this.networkChangeState = -1;
        processName = processName.length() <= 0 ? yze.a.b(context) : processName;
        StringBuilder sb3 = new StringBuilder();
        sb3.append(productId);
        sb3.append('_');
        sb3.append(processName);
        sb3.append(env.isDebug() ? "_test" : "");
        this.configDirName = sb3.toString();
        this.databasePrefix = "Nearx_" + this.configDirName + '_' + this.conditionDirName + '_';
        StringBuilder sb4 = new StringBuilder();
        sb4.append("CloudConfig@Nearx_");
        sb4.append(iao.i(this.configDirName));
        sb4.append('_');
        sb4.append(this.conditionDirName);
        String string3 = sb4.toString();
        this.sharePreferenceKey = string3;
        this.dirSp = new DirConfigSp(context, string3);
        this.sharedPreferenceDir = LazyKt.lazy(new Function0<File>() { // from class: com.heytap.nearx.cloudconfig.datasource.DirConfig$sharedPreferenceDir$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @Nullable
            public final File invoke() {
                return new File(this.this$0.context.getDataDir(), "shared_prefs");
            }
        });
        this.configDir = LazyKt.lazy(new Function0<File>() { // from class: com.heytap.nearx.cloudconfig.datasource.DirConfig$configDir$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            public final File invoke() {
                if (configRootDir.length() <= 0) {
                    return this.this$0.context.getDir(this.this$0.configDirName, 0);
                }
                File file = new File(configRootDir + File.separator + this.this$0.configDirName);
                if (file.exists() || file.mkdirs()) {
                    return file;
                }
                DirConfig.C(this.this$0, "create Dir[" + file + "] failed.., use Default Dir", null, 1, null);
                return this.this$0.context.getDir(this.this$0.configDirName, 0);
            }
        });
        this.conditionDir = LazyKt.lazy(new Function0<File>() { // from class: com.heytap.nearx.cloudconfig.datasource.DirConfig$conditionDir$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final File invoke() {
                File file = new File(this.this$0.u() + File.separator + this.this$0.conditionDirName);
                if (!file.exists()) {
                    file.mkdir();
                }
                return file;
            }
        });
        this.conditionDirs = LazyKt.lazy(new Function0<File>() { // from class: com.heytap.nearx.cloudconfig.datasource.DirConfig$conditionDirs$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final File invoke() {
                File file = new File(this.this$0.u() + File.separator + this.this$0.conditionDirNames);
                if (!file.exists()) {
                    file.mkdir();
                }
                return file;
            }
        });
        this.fileConfigDir = LazyKt.lazy(new Function0<File>() { // from class: com.heytap.nearx.cloudconfig.datasource.DirConfig$fileConfigDir$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final File invoke() {
                this.this$0.A();
                File file = new File(this.this$0.s() + File.separator + "files");
                if (!file.exists()) {
                    file.mkdir();
                }
                return file;
            }
        });
        this.tempConfigDir = LazyKt.lazy(new Function0<File>() { // from class: com.heytap.nearx.cloudconfig.datasource.DirConfig$tempConfigDir$2
            {
                super(0);
            }

            /* JADX WARN: Can't rename method to resolve collision */
            @Override // kotlin.jvm.functions.Function0
            @NotNull
            public final File invoke() {
                File file = new File(this.this$0.s() + File.separator + "temp");
                if (!file.exists()) {
                    file.mkdirs();
                }
                return file;
            }
        });
    }

    public static /* synthetic */ void C(DirConfig dirConfig, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str2 = "DirData";
        }
        dirConfig.B(str, str2);
    }

    public static /* synthetic */ int m(DirConfig dirConfig, String str, int i, int i2, Object obj) {
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return dirConfig.l(str, i);
    }

    public final boolean A() {
        StringBuilder sb = new StringBuilder();
        sb.append(r());
        String str = File.separator;
        sb.append(str);
        sb.append("files");
        File file = new File(sb.toString());
        File file2 = new File(t() + str + "files");
        if (file.exists() && J(file) != null) {
            this.conditionDires = r();
            return false;
        }
        if (!file2.exists() || J(file2) == null) {
            this.conditionDires = r();
            return false;
        }
        b2b.c(b2b.b, "DirConfig", "ready to use compatible config and direction !", null, new Object[0], 4, null);
        this.conditionDirName = this.conditionDirNames;
        this.conditionDires = t();
        this.databasePrefix = "Nearx_" + this.configDirName + '_' + this.conditionDirName + '_';
        StringBuilder sb2 = new StringBuilder();
        sb2.append("CloudConfig@Nearx_");
        sb2.append(iao.i(this.configDirName));
        sb2.append('_');
        sb2.append(this.conditionDirName);
        String string = sb2.toString();
        this.sharePreferenceKey = string;
        this.dirSp = new DirConfigSp(this.context, string);
        return true;
    }

    public final void B(@NotNull String str, String str2) {
        n2b n2bVar = this.logger;
        if (n2bVar != null) {
            n2b.b(n2bVar, str2, str, null, null, 12, null);
        }
    }

    public final int D() {
        return this.dirSp.c("ProductVersion", 0);
    }

    public final void E(int code) {
        this.networkChangeState = code;
    }

    public final void F(@NotNull String configId, int versionCode) {
        Intrinsics.checkParameterIsNotNull(configId, "configId");
        this.dirSp.i(configId, versionCode);
    }

    public final void G(int productMaxVersion) {
        this.dirSp.i("ProductVersion", productMaxVersion);
        B("update product version. {ProductVersion -> " + productMaxVersion + AbstractJsonLexerKt.END_OBJ, "DataSource");
    }

    public final void H(int type, List<ConfigData> configList, File file) {
        Object next;
        Pair<String, Integer> pairK = k(type, file);
        String strComponent1 = pairK.component1();
        int iIntValue = pairK.component2().intValue();
        Iterator<T> it = configList.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (Intrinsics.areEqual(((ConfigData) next).getConfigId(), strComponent1)) {
                    break;
                }
            }
        }
        ConfigData configData = (ConfigData) next;
        if (configData == null) {
            configList.add(new ConfigData(strComponent1, type, iIntValue));
            return;
        }
        if (configData.getConfigVersion() >= iIntValue) {
            C(this, "delete old data source(" + type + "): " + configData, null, 1, null);
            o(type, file);
            return;
        }
        File file2 = new File(ur9.a.a(this, strComponent1, configData.getConfigVersion(), type, null, 8, null));
        o(type, file2);
        C(this, "delete old data source(" + type + "): " + file2, null, 1, null);
        configList.add(0, new ConfigData(strComponent1, type, iIntValue));
    }

    @NotNull
    public final List<ConfigData> I() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        File[] fileArrListFiles = v().listFiles(e.a);
        if (fileArrListFiles != null) {
            for (File config : fileArrListFiles) {
                C(this, ">> local cached fileConfig is " + config, null, 1, null);
                Intrinsics.checkExpressionValueIsNotNull(config, "config");
                if (config.isFile()) {
                    H(2, copyOnWriteArrayList, config);
                } else {
                    H(3, copyOnWriteArrayList, config);
                }
            }
        }
        String[] strArrDatabaseList = this.context.databaseList();
        Intrinsics.checkExpressionValueIsNotNull(strArrDatabaseList, "context.databaseList()");
        ArrayList<String> arrayList = new ArrayList();
        for (String name : strArrDatabaseList) {
            Intrinsics.checkExpressionValueIsNotNull(name, "name");
            if (new Regex('^' + this.databasePrefix + "\\S+@\\d+$").matches(name)) {
                arrayList.add(name);
            }
        }
        for (String str : arrayList) {
            C(this, ">> find local config database is [" + str + AbstractJsonLexerKt.END_LIST, null, 1, null);
            H(1, copyOnWriteArrayList, new File(str));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : copyOnWriteArrayList) {
            if (hashSet.add(((ConfigData) obj).getConfigId())) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    @NotNull
    public final List<ConfigData> J(@NotNull File fileConfigDir) {
        Intrinsics.checkParameterIsNotNull(fileConfigDir, "fileConfigDir");
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        File[] fileArrListFiles = fileConfigDir.listFiles(d.a);
        if (fileArrListFiles != null) {
            for (File config : fileArrListFiles) {
                C(this, ">> local cached fileConfig is " + config, null, 1, null);
                Intrinsics.checkExpressionValueIsNotNull(config, "config");
                if (config.isFile()) {
                    H(2, copyOnWriteArrayList, config);
                } else {
                    H(3, copyOnWriteArrayList, config);
                }
            }
        }
        String[] strArrDatabaseList = this.context.databaseList();
        Intrinsics.checkExpressionValueIsNotNull(strArrDatabaseList, "context.databaseList()");
        ArrayList<String> arrayList = new ArrayList();
        for (String name : strArrDatabaseList) {
            Intrinsics.checkExpressionValueIsNotNull(name, "name");
            if (new Regex('^' + this.databasePrefix + "\\S+@\\d+$").matches(name)) {
                arrayList.add(name);
            }
        }
        for (String str : arrayList) {
            C(this, ">> find local config database is [" + str + AbstractJsonLexerKt.END_LIST, null, 1, null);
            H(1, copyOnWriteArrayList, new File(str));
        }
        HashSet hashSet = new HashSet();
        ArrayList arrayList2 = new ArrayList();
        for (Object obj : copyOnWriteArrayList) {
            if (hashSet.add(((ConfigData) obj).getConfigId())) {
                arrayList2.add(obj);
            }
        }
        return arrayList2;
    }

    @Override // com.oplus.aiunit.vision.ur9
    @NotNull
    public String a(@NotNull String configId, int configVersion, int configType, @NotNull String endfix) {
        Intrinsics.checkParameterIsNotNull(configId, "configId");
        Intrinsics.checkParameterIsNotNull(endfix, "endfix");
        String str = configId + '@' + configVersion;
        if (configType == 1) {
            File databasePath = this.context.getDatabasePath(this.databasePrefix + str);
            Intrinsics.checkExpressionValueIsNotNull(databasePath, "context.getDatabasePath(…tabasePrefix$filePrefix\")");
            String absolutePath = databasePath.getAbsolutePath();
            Intrinsics.checkExpressionValueIsNotNull(absolutePath, "context.getDatabasePath(…filePrefix\").absolutePath");
            return absolutePath;
        }
        if (configType == 2) {
            return v() + File.separator + "Nearx_" + str;
        }
        if (configType == 3) {
            StringBuilder sb = new StringBuilder();
            sb.append(v());
            String str2 = File.separator;
            sb.append(str2);
            sb.append(str2);
            sb.append("Nearx_");
            sb.append(str);
            return sb.toString();
        }
        return n() + File.separator + "Nearx_" + str + '_' + UUID.randomUUID() + '_' + endfix;
    }

    public final void i(@NotNull String configId, int configType, @NotNull File configFile) {
        File[] fileArrListFiles;
        Intrinsics.checkParameterIsNotNull(configId, "configId");
        Intrinsics.checkParameterIsNotNull(configFile, "configFile");
        int i = 0;
        if (configType != 1) {
            File parentFile = configFile.getParentFile();
            if (parentFile != null && (fileArrListFiles = parentFile.listFiles(new b(configId))) != null) {
                int length = fileArrListFiles.length;
                while (i < length) {
                    File file = fileArrListFiles[i];
                    file.delete();
                    C(this, "delete old data source(" + configType + "): " + file, null, 1, null);
                    i++;
                }
            }
        } else {
            String[] strArrDatabaseList = this.context.databaseList();
            Intrinsics.checkExpressionValueIsNotNull(strArrDatabaseList, "context.databaseList()");
            ArrayList<String> arrayList = new ArrayList();
            int length2 = strArrDatabaseList.length;
            while (i < length2) {
                String name = strArrDatabaseList[i];
                Intrinsics.checkExpressionValueIsNotNull(name, "name");
                if (new Regex('^' + this.databasePrefix + configId + "@\\d+$").matches(name)) {
                    arrayList.add(name);
                }
                i++;
            }
            for (String str : arrayList) {
                this.context.deleteDatabase(str);
                C(this, "delete old data source(" + configType + "): " + str, null, 1, null);
            }
        }
        this.dirSp.j(configId);
    }

    public final void j() {
        File[] fileArrListFiles;
        File[] fileArrListFiles2 = u().listFiles();
        Intrinsics.checkExpressionValueIsNotNull(fileArrListFiles2, "configDir.listFiles()");
        ArrayList<File> arrayList = new ArrayList();
        for (File it : fileArrListFiles2) {
            Intrinsics.checkExpressionValueIsNotNull(it, "it");
            String name = it.getName();
            Intrinsics.checkExpressionValueIsNotNull(name, "it.name");
            if (StringsKt.startsWith$default(name, "Nearx", false, 2, (Object) null) && !Intrinsics.areEqual(it.getName(), this.conditionDirName)) {
                arrayList.add(it);
            }
        }
        for (File it2 : arrayList) {
            C(this, "delete other conditions file source: " + it2, null, 1, null);
            Intrinsics.checkExpressionValueIsNotNull(it2, "it");
            p(it2);
        }
        String[] strArrDatabaseList = this.context.databaseList();
        Intrinsics.checkExpressionValueIsNotNull(strArrDatabaseList, "context.databaseList()");
        ArrayList<String> arrayList2 = new ArrayList();
        for (String name2 : strArrDatabaseList) {
            Intrinsics.checkExpressionValueIsNotNull(name2, "name");
            if (new Regex("Nearx_" + this.configDirName + "_\\S+@\\d+$").matches(name2)) {
                if (!new Regex('^' + this.databasePrefix + "\\S+@\\d+$").matches(name2)) {
                    arrayList2.add(name2);
                }
            }
        }
        for (String str : arrayList2) {
            C(this, "delete other conditions data source: " + str, null, 1, null);
            this.context.deleteDatabase(str);
        }
        File fileF = this.dirSp.f();
        if (fileF == null || (fileArrListFiles = fileF.listFiles(new c())) == null) {
            return;
        }
        for (File file : fileArrListFiles) {
            C(this, "delete other conditions sharedPreference: " + file, null, 1, null);
            DirConfigSp dirConfigSp = this.dirSp;
            Context context = this.context;
            Intrinsics.checkExpressionValueIsNotNull(file, "file");
            dirConfigSp.a(context, FilesKt.getNameWithoutExtension(file));
            file.delete();
        }
    }

    public final Pair<String, Integer> k(int type, File config) {
        String name = config.getName();
        Intrinsics.checkExpressionValueIsNotNull(name, "config.name");
        int length = ((type == 2 || type == 3) ? "Nearx_" : this.databasePrefix).length();
        if (name == null) {
            throw new TypeCastException("null cannot be cast to non-null type java.lang.String");
        }
        String strSubstring = name.substring(length);
        Intrinsics.checkExpressionValueIsNotNull(strSubstring, "(this as java.lang.String).substring(startIndex)");
        List listSplit$default = StringsKt.split$default((CharSequence) strSubstring, new String[]{"@"}, false, 0, 6, (Object) null);
        Object objFirst = CollectionsKt.first((List<? extends Object>) listSplit$default);
        Integer intOrNull = StringsKt.toIntOrNull((String) CollectionsKt.last(listSplit$default));
        return new Pair<>(objFirst, Integer.valueOf(intOrNull != null ? intOrNull.intValue() : 0));
    }

    public final int l(@NotNull String configId, int defaultVersion) {
        Intrinsics.checkParameterIsNotNull(configId, "configId");
        return this.dirSp.c(configId, defaultVersion);
    }

    public final File n() {
        StringBuilder sb = new StringBuilder();
        File file = this.conditionDires;
        if (file == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conditionDires");
        }
        sb.append(file);
        sb.append(File.separator);
        sb.append("temp");
        File file2 = new File(sb.toString());
        if (!file2.exists()) {
            file2.mkdirs();
        }
        return file2;
    }

    public final void o(int configType, File configFile) {
        if (configType == 1) {
            this.context.deleteDatabase(configFile.getName());
        } else {
            configFile.delete();
        }
    }

    public final void p(File file) {
        File[] fileArrListFiles;
        if (file.isDirectory() && (fileArrListFiles = file.listFiles()) != null) {
            for (File it : fileArrListFiles) {
                Intrinsics.checkExpressionValueIsNotNull(it, "it");
                p(it);
            }
        }
        file.delete();
    }

    public final int q() {
        return this.dirSp.c("ConditionsDimen", 0);
    }

    public final File r() {
        return (File) this.conditionDir.getValue();
    }

    @NotNull
    public final File s() {
        File file = this.conditionDires;
        if (file == null) {
            Intrinsics.throwUninitializedPropertyAccessException("conditionDires");
        }
        return file;
    }

    public final File t() {
        return (File) this.conditionDirs.getValue();
    }

    public final File u() {
        return (File) this.configDir.getValue();
    }

    public final File v() {
        return (File) this.fileConfigDir.getValue();
    }

    /* renamed from: w, reason: from getter */
    public final boolean getNetworkChangeUpdateSwitch() {
        return this.networkChangeUpdateSwitch;
    }

    /* renamed from: x, reason: from getter */
    public final int getNetworkChangeState() {
        return this.networkChangeState;
    }

    public final boolean y(@NotNull String configId, int configVersion) {
        Intrinsics.checkParameterIsNotNull(configId, "configId");
        return this.dirSp.b(configId + '_' + configVersion, false);
    }

    public final void z(@NotNull String configId, int configVersion) {
        Intrinsics.checkParameterIsNotNull(configId, "configId");
        this.dirSp.h(configId + '_' + configVersion, true);
    }
}
