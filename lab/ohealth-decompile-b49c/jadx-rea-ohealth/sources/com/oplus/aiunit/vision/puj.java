package com.oplus.aiunit.vision;

import android.content.Context;
import android.text.SpannableString;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextPaint;
import android.text.method.LinkMovementMethod;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.ClickableSpan;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;

@Metadata(d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a!\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a\u0019\u0010\n\u001a\u00020\t*\u00020\u00032\u0006\u0010\b\u001a\u00020\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a7\u0010\u0013\u001a\u00020\u0012*\u00020\f2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\u0004\b\u0013\u0010\u0014\u001a7\u0010\u0016\u001a\u00020\u0005*\u00020\u00152\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\u00012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00050\u0010¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, d2 = {"Landroid/text/SpannableStringBuilder;", "", "size", "", "text", "", "c", "(Landroid/text/SpannableStringBuilder;ILjava/lang/String;)V", "color", "Landroid/text/SpannedString;", "d", "(Ljava/lang/String;I)Landroid/text/SpannedString;", "Landroid/content/Context;", "", TtmlNode.ATTR_TTS_ORIGIN, "key", "Lkotlin/Function0;", "click", "Landroid/text/SpannableString;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "(Landroid/content/Context;Ljava/lang/CharSequence;Ljava/lang/String;ILkotlin/jvm/functions/Function0;)Landroid/text/SpannableString;", "Landroid/widget/TextView;", "b", "(Landroid/widget/TextView;Ljava/lang/CharSequence;Ljava/lang/String;ILkotlin/jvm/functions/Function0;)V", "lib_ui_release"}, k = 2, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nSpannableHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SpannableHelper.kt\ncom/heytap/sporthealth/blib/helper/SpannableHelperKt\n+ 2 SpannableStringBuilder.kt\nandroidx/core/text/SpannableStringBuilderKt\n*L\n1#1,72:1\n57#2,4:73\n74#2,4:77\n74#2,4:81\n41#2,2:85\n115#2:87\n74#2,4:88\n43#2:92\n*S KotlinDebug\n*F\n+ 1 SpannableHelper.kt\ncom/heytap/sporthealth/blib/helper/SpannableHelperKt\n*L\n20#1:73,4\n26#1:77,4\n32#1:81,4\n46#1:85,2\n47#1:87\n47#1:88,4\n46#1:92\n*E\n"})
/* loaded from: classes10.dex */
public final class puj {

    @Metadata(d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, d2 = {"com/oplus/aiunit/vision/puj$a", "Landroid/text/style/ClickableSpan;", "Landroid/text/TextPaint;", "ds", "", "updateDrawState", "(Landroid/text/TextPaint;)V", "Landroid/view/View;", "widget", "onClick", "(Landroid/view/View;)V", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a extends ClickableSpan {
        public final /* synthetic */ int a;
        public final /* synthetic */ Function0<Unit> b;

        public a(int i, Function0<Unit> function0) {
            this.a = i;
            this.b = function0;
        }

        @Override // android.text.style.ClickableSpan
        public void onClick(View widget) {
            Intrinsics.checkNotNullParameter(widget, "widget");
            this.b.invoke();
        }

        @Override // android.text.style.ClickableSpan, android.text.style.CharacterStyle
        public void updateDrawState(TextPaint ds) {
            Intrinsics.checkNotNullParameter(ds, "ds");
            ds.setUnderlineText(false);
            ds.setColor(this.a);
        }
    }

    @NotNull
    public static final SpannableString a(@NotNull Context context, @NotNull CharSequence origin, @NotNull String key, int i, @NotNull Function0<Unit> click) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(click, "click");
        SpannableString spannableString = new SpannableString(origin);
        a aVar = new a(i, click);
        MatchResult matchResultFind$default = Regex.find$default(new Regex(key), origin, 0, 2, null);
        Intrinsics.checkNotNull(matchResultFind$default);
        spannableString.setSpan(aVar, matchResultFind$default.getRange().getFirst(), matchResultFind$default.getRange().getLast() + 1, 33);
        return spannableString;
    }

    public static final void b(@NotNull TextView textView, @NotNull CharSequence origin, @NotNull String key, int i, @NotNull Function0<Unit> click) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(click, "click");
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        Context context = textView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        textView.setText(a(context, origin, key, i, click));
    }

    public static final void c(@NotNull SpannableStringBuilder spannableStringBuilder, int i, @NotNull String text) {
        Intrinsics.checkNotNullParameter(spannableStringBuilder, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        AbsoluteSizeSpan absoluteSizeSpan = new AbsoluteSizeSpan(w0h.b(i));
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) text);
        spannableStringBuilder.setSpan(absoluteSizeSpan, length, spannableStringBuilder.length(), 17);
    }

    @NotNull
    public static final SpannedString d(@NotNull String str, int i) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
        ForegroundColorSpan foregroundColorSpan = new ForegroundColorSpan(i);
        int length = spannableStringBuilder.length();
        spannableStringBuilder.append((CharSequence) str);
        spannableStringBuilder.setSpan(foregroundColorSpan, length, spannableStringBuilder.length(), 17);
        return new SpannedString(spannableStringBuilder);
    }
}
