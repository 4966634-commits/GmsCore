package com.oplus.aiunit.vision;

import androidx.media3.exoplayer.upstream.CmcdData;
import com.heytap.accessory.constant.Constants;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u001a\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002BO\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\u0014\b\u0002\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007\u0012\u0014\b\u0002\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u0007\u0012\b\b\u0002\u0010\n\u001a\u00020\u0005¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0010\u001a\b\u0012\u0004\u0012\u00028\u00000\u00002\u0016\u0010\u000f\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00018\u00000\r¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0013\u001a\u00020\u00122\u0014\u0010\u000f\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u00050\r¢\u0006\u0004\b\u0013\u0010\u0014J\u001d\u0010\u0017\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0016\u001a\u00020\u0003¢\u0006\u0004\b\u0017\u0010\u0018R4\u0010\u001d\u001a\u0014\u0012\u0006\u0012\u0004\u0018\u00010\u000e\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0019\u001a\u0004\b\u001a\u0010\u001b\"\u0004\b\u001c\u0010\u0014R2\u0010!\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00018\u0000\u0012\u0004\u0012\u00020\u0005\u0018\u00010\r8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001f\u0010\u001b\"\u0004\b \u0010\u0014R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u001f\u0010\"\u001a\u0004\b#\u0010$R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R#\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00078\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R#\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\u00078\u0006¢\u0006\f\n\u0004\b+\u0010)\u001a\u0004\b+\u0010*R\u0017\u0010\n\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010&\u001a\u0004\b\u001e\u0010'¨\u0006,"}, d2 = {"Lcom/oplus/aiunit/vision/tg6;", "RESULT", "", "", "path", "", "checkSign", "", "header", "param", "addTapGlsbHeader", "<init>", "(Ljava/lang/String;ZLjava/util/Map;Ljava/util/Map;Z)V", "Lkotlin/Function1;", "Lcom/oplus/aiunit/vision/q2i;", Constants.EXTRA_INTENT_ACTION, "j", "(Lkotlin/jvm/functions/Function1;)Lcom/oplus/aiunit/vision/tg6;", "", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Lkotlin/jvm/functions/Function1;)V", "name", "value", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "(Ljava/lang/String;Ljava/lang/String;)V", "Lkotlin/jvm/functions/Function1;", "g", "()Lkotlin/jvm/functions/Function1;", "setParseAction", "parseAction", "b", "c", "setCheckAction", "checkAction", "Ljava/lang/String;", CmcdData.STREAMING_FORMAT_HLS, "()Ljava/lang/String;", "d", "Z", "()Z", "e", "Ljava/util/Map;", "()Ljava/util/Map;", "f", "httpdns_release"}, k = 1, mv = {1, 4, 0})
/* loaded from: classes2.dex */
public final class tg6<RESULT> {

    /* renamed from: a, reason: from kotlin metadata */
    @Nullable
    public Function1<? super q2i, ? extends RESULT> parseAction;

    /* renamed from: b, reason: from kotlin metadata */
    @Nullable
    public Function1<? super RESULT, Boolean> checkAction;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final String path;

    /* renamed from: d, reason: from kotlin metadata */
    public final boolean checkSign;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final Map<String, String> header;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final Map<String, String> param;

    /* renamed from: g, reason: from kotlin metadata */
    public final boolean addTapGlsbHeader;

    public tg6(@NotNull String path, boolean z, @NotNull Map<String, String> header, @NotNull Map<String, String> param, boolean z2) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(param, "param");
        this.path = path;
        this.checkSign = z;
        this.header = header;
        this.param = param;
        this.addTapGlsbHeader = z2;
    }

    public final void a(@NotNull Function1<? super RESULT, Boolean> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.checkAction = action;
    }

    /* renamed from: b, reason: from getter */
    public final boolean getAddTapGlsbHeader() {
        return this.addTapGlsbHeader;
    }

    @Nullable
    public final Function1<RESULT, Boolean> c() {
        return this.checkAction;
    }

    /* renamed from: d, reason: from getter */
    public final boolean getCheckSign() {
        return this.checkSign;
    }

    @NotNull
    public final Map<String, String> e() {
        return this.header;
    }

    @NotNull
    public final Map<String, String> f() {
        return this.param;
    }

    @Nullable
    public final Function1<q2i, RESULT> g() {
        return this.parseAction;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    public final void i(@NotNull String name, @NotNull String value) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(value, "value");
        this.param.put(name, value);
    }

    @NotNull
    public final tg6<RESULT> j(@NotNull Function1<? super q2i, ? extends RESULT> action) {
        Intrinsics.checkNotNullParameter(action, "action");
        this.parseAction = action;
        return this;
    }

    public /* synthetic */ tg6(String str, boolean z, Map map, Map map2, boolean z2, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i & 2) != 0 ? false : z, (i & 4) != 0 ? new LinkedHashMap() : map, (i & 8) != 0 ? new LinkedHashMap() : map2, (i & 16) != 0 ? false : z2);
    }
}
