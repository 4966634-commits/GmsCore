package com.oplus.aiunit.vision;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.format.DateFormat;
import android.util.TypedValue;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.media3.exoplayer.MediaPeriodQueue;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.band.cities.CityBean;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watch.watchface.view.WatchFaceView;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.collections.ArraysKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0010\u0019\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\r\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J/\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ%\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\u0010J+\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0017\u001a\u00020\u0004¢\u0006\u0004\b\u0018\u0010\u0019J1\u0010\u001b\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\u001a\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u001b\u0010\u001cJ'\u0010$\u001a\u00020#2\u0006\u0010\u001e\u001a\u00020\u001d2\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!H\u0000¢\u0006\u0004\b$\u0010%J!\u0010)\u001a\u00020(2\u0006\u0010'\u001a\u00020&2\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011H\u0002¢\u0006\u0004\b)\u0010*J)\u0010+\u001a\u00020\f2\u0006\u0010'\u001a\u00020&2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b+\u0010,J!\u0010-\u001a\u0004\u0018\u00010\n2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b-\u0010.J)\u00101\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00100\u001a\u00020/2\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0002¢\u0006\u0004\b1\u00102J'\u00105\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00104\u001a\u0002032\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b5\u00106J\u001f\u00107\u001a\u00020#2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b7\u00108J\u001f\u0010;\u001a\u00020:2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u00109\u001a\u00020#H\u0002¢\u0006\u0004\b;\u0010<J\u0013\u0010=\u001a\u00020#*\u00020#H\u0002¢\u0006\u0004\b=\u0010>R\u0014\u0010B\u001a\u00020?8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b@\u0010A¨\u0006C"}, d2 = {"Lcom/oplus/aiunit/vision/odi;", "", "<init>", "()V", "Landroid/view/View;", "root", "Landroid/content/Context;", "context", "Lcom/oplus/aiunit/vision/udi;", "model", "Landroid/graphics/Bitmap;", "previewBitmap", "", "j", "(Landroid/view/View;Landroid/content/Context;Lcom/oplus/aiunit/vision/udi;Landroid/graphics/Bitmap;)V", CmcdData.STREAM_TYPE_LIVE, "(Landroid/view/View;Landroid/content/Context;Lcom/oplus/aiunit/vision/udi;)V", "Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;", "deviceInfo", "", "allowRetry", "g", "(Landroid/view/View;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;Z)V", "cardRoot", "f", "(Landroid/view/View;)V", "blurredBitmap", "d", "(Landroid/view/View;Lcom/oplus/aiunit/vision/udi;Landroid/graphics/Bitmap;Landroid/graphics/Bitmap;)V", "", "order", "Ljava/util/Locale;", CityBean.LOCALE, "", "timeMillis", "", "t", "([CLjava/util/Locale;J)Ljava/lang/String;", "Lcom/heytap/health/watch/watchface/view/WatchFaceView;", "watchFaceView", "", "q", "(Lcom/heytap/health/watch/watchface/view/WatchFaceView;Lcom/heytap/health/watch/watchface/proto/Proto$DeviceInfo;)F", "n", "(Lcom/heytap/health/watch/watchface/view/WatchFaceView;Lcom/oplus/aiunit/vision/udi;Landroid/graphics/Bitmap;)V", TtmlNode.TAG_P, "(Landroid/content/Context;Lcom/oplus/aiunit/vision/udi;)Landroid/graphics/Bitmap;", "Landroid/widget/ImageView;", "ivBlur", "k", "(Landroid/content/Context;Landroid/widget/ImageView;Landroid/graphics/Bitmap;)V", "Landroid/widget/TextView;", "tvExpireTime", CmcdData.OBJECT_TYPE_MANIFEST, "(Landroid/content/Context;Landroid/widget/TextView;Lcom/oplus/aiunit/vision/udi;)V", "r", "(Landroid/content/Context;J)Ljava/lang/String;", "code", "", "o", "(Landroid/content/Context;Ljava/lang/String;)Ljava/lang/CharSequence;", "u", "(Ljava/lang/String;)Ljava/lang/String;", "Lkotlin/text/Regex;", "b", "Lkotlin/text/Regex;", "SHARE_CODE_PLACEHOLDER", "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nShareImageCardBinder.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ShareImageCardBinder.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/image/ShareImageCardBinder\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Strings.kt\nkotlin/text/StringsKt___StringsKt\n*L\n1#1,237:1\n1#2:238\n975#3:239\n1046#3,3:240\n*S KotlinDebug\n*F\n+ 1 ShareImageCardBinder.kt\ncom/heytap/health/watch/watchface/business/mine/sharecode/image/ShareImageCardBinder\n*L\n232#1:239\n232#1:240,3\n*E\n"})
/* loaded from: classes2.dex */
public final class odi {

    @NotNull
    public static final odi a = new odi();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Regex SHARE_CODE_PLACEHOLDER = new Regex("%\\d*\\$?s");
    public static final int c = 8;

    public static final void e(View view, ShareImageModel shareImageModel) throws Resources.NotFoundException {
        h(a, view, shareImageModel.getDeviceInfo(), false, 4, null);
    }

    public static /* synthetic */ void h(odi odiVar, View view, Proto.DeviceInfo deviceInfo, boolean z, int i, Object obj) throws Resources.NotFoundException {
        if ((i & 2) != 0) {
            deviceInfo = null;
        }
        if ((i & 4) != 0) {
            z = true;
        }
        odiVar.g(view, deviceInfo, z);
    }

    public static final void i(View view, Proto.DeviceInfo deviceInfo) throws Resources.NotFoundException {
        a.g(view, deviceInfo, false);
    }

    public static final CharSequence s(char c2) {
        return c2 != 'M' ? c2 != 'y' ? "dd" : "yyyy" : "MM";
    }

    public final void d(@NotNull final View root, @NotNull final ShareImageModel model, @Nullable Bitmap previewBitmap, @Nullable Bitmap blurredBitmap) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(model, "model");
        Context context = root.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        l(root, context, model);
        WatchFaceView watchFaceView = (WatchFaceView) root.findViewById(com.heytap.health.watch.watchface.R$id.wfv_share_preview);
        ImageView imageView = (ImageView) root.findViewById(com.heytap.health.watch.watchface.R$id.iv_blur_background);
        Intrinsics.checkNotNull(watchFaceView);
        n(watchFaceView, model, previewBitmap);
        imageView.setImageBitmap(blurredBitmap);
        root.post(new Runnable() { // from class: com.oplus.aiunit.vision.mdi
            @Override // java.lang.Runnable
            public final void run() throws Resources.NotFoundException {
                odi.e(root, model);
            }
        });
    }

    public final void f(@NotNull View cardRoot) {
        Intrinsics.checkNotNullParameter(cardRoot, "cardRoot");
        cardRoot.setPivotX(cardRoot.getResources().getDimension(com.heytap.health.watch.watchface.R$dimen.watch_face_share_image_card_width) / 2.0f);
        cardRoot.setPivotY(cardRoot.getResources().getDimension(com.heytap.health.watch.watchface.R$dimen.watch_face_share_image_card_height) / 2.0f);
        cardRoot.setScaleX(0.8888889f);
        cardRoot.setScaleY(0.8888889f);
    }

    public final void g(@NotNull final View root, @Nullable final Proto.DeviceInfo deviceInfo, boolean allowRetry) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(root, "root");
        WatchFaceView watchFaceView = (WatchFaceView) root.findViewById(com.heytap.health.watch.watchface.R$id.wfv_share_preview);
        if (watchFaceView == null) {
            return;
        }
        int width = watchFaceView.getWidth();
        int width2 = root.getWidth();
        if (width <= 0 || width2 <= 0) {
            if (allowRetry) {
                root.post(new Runnable() { // from class: com.oplus.aiunit.vision.ndi
                    @Override // java.lang.Runnable
                    public final void run() throws Resources.NotFoundException {
                        odi.i(root, deviceInfo);
                    }
                });
                return;
            }
            return;
        }
        float f = width;
        float fQ = ((q(watchFaceView, deviceInfo) * (width2 / 360.0f)) * 1.5909091f) / f;
        watchFaceView.setPivotX(f / 2.0f);
        watchFaceView.setPivotY(watchFaceView.getHeight() / 2.0f);
        watchFaceView.setScaleX(fQ);
        watchFaceView.setScaleY(fQ);
    }

    public final void j(@NotNull View root, @NotNull Context context, @NotNull ShareImageModel model, @Nullable Bitmap previewBitmap) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        ImageView imageView = (ImageView) root.findViewById(com.heytap.health.watch.watchface.R$id.iv_blur_background);
        WatchFaceView watchFaceView = (WatchFaceView) root.findViewById(com.heytap.health.watch.watchface.R$id.wfv_share_preview);
        l(root, context, model);
        Intrinsics.checkNotNull(watchFaceView);
        n(watchFaceView, model, previewBitmap);
        Intrinsics.checkNotNull(imageView);
        k(context, imageView, previewBitmap);
    }

    public final void k(Context context, ImageView ivBlur, Bitmap previewBitmap) {
        if (previewBitmap == null) {
            ivBlur.setImageDrawable(null);
        } else {
            ivBlur.setImageBitmap(kdi.a.c(context, previewBitmap));
        }
    }

    public final void l(@NotNull View root, @NotNull Context context, @NotNull ShareImageModel model) {
        String string;
        String string2;
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(model, "model");
        TextView textView = (TextView) root.findViewById(com.heytap.health.watch.watchface.R$id.tv_creator);
        int i = com.heytap.health.watch.watchface.R$string.watch_face_share_image_footer_created_by;
        String creatorName = model.getCreatorName();
        String str = "";
        if (creatorName == null || (string = StringsKt.trim((CharSequence) creatorName).toString()) == null) {
            string = "";
        }
        textView.setText(context.getString(i, string));
        String string3 = StringsKt.trim((CharSequence) model.getDeviceDisplayName()).toString();
        if (string3.length() == 0) {
            string3 = context.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_image_device_unknown);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
        }
        ((TextView) root.findViewById(com.heytap.health.watch.watchface.R$id.tv_device_name)).setText(string3);
        ((TextView) root.findViewById(com.heytap.health.watch.watchface.R$id.tv_supported_devices)).setText(context.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_image_supported_devices, string3));
        String wfName = model.getWfName();
        String string4 = wfName != null ? StringsKt.trim((CharSequence) wfName).toString() : null;
        if (string4 == null) {
            string4 = "";
        }
        TextView textView2 = (TextView) root.findViewById(com.heytap.health.watch.watchface.R$id.tv_wf_name);
        if (string4.length() == 0) {
            textView2.setVisibility(8);
        } else {
            textView2.setVisibility(0);
            textView2.setText(string4);
        }
        TextView textView3 = (TextView) root.findViewById(com.heytap.health.watch.watchface.R$id.tv_share_code);
        String shareCode = model.getShareCode();
        if (shareCode != null && (string2 = StringsKt.trim((CharSequence) shareCode).toString()) != null) {
            str = string2;
        }
        textView3.setText(o(context, str));
        ((TextView) root.findViewById(com.heytap.health.watch.watchface.R$id.tv_redeem_path)).setText(context.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_image_redeem_path));
        View viewFindViewById = root.findViewById(com.heytap.health.watch.watchface.R$id.tv_expire_time);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
        m(context, (TextView) viewFindViewById, model);
    }

    public final void m(Context context, TextView tvExpireTime, ShareImageModel model) {
        Long expireTimeMillis = model.getExpireTimeMillis();
        tvExpireTime.setVisibility(0);
        tvExpireTime.setText(context.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_image_expire_time, (expireTimeMillis == null || expireTimeMillis.longValue() <= 0) ? "--" : r(context, expireTimeMillis.longValue())));
    }

    public final void n(WatchFaceView watchFaceView, ShareImageModel model, Bitmap previewBitmap) {
        if (previewBitmap == null) {
            Context context = watchFaceView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            previewBitmap = p(context, model);
        }
        efi.a.a(watchFaceView, model.getDeviceInfo(), previewBitmap);
        watchFaceView.requestLayout();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final CharSequence o(Context context, String code) {
        String strM4889constructorimpl;
        String strM4889constructorimpl2;
        String string = context.getString(com.heytap.health.watch.watchface.R$string.watch_face_share_image_share_code);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        MatchResult matchResultFind$default = Regex.find$default(SHARE_CODE_PLACEHOLDER, string, 0, 2, null);
        if (matchResultFind$default == null || code.length() == 0) {
            try {
                Result.Companion companion = Result.INSTANCE;
                StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
                String str = String.format(string, Arrays.copyOf(new Object[]{code}, 1));
                Intrinsics.checkNotNullExpressionValue(str, "format(...)");
                strM4889constructorimpl = Result.m4889constructorimpl(str);
            } catch (Throwable th) {
                Result.Companion companion2 = Result.INSTANCE;
                strM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
            }
            if (!Result.m4895isFailureimpl(strM4889constructorimpl)) {
                string = strM4889constructorimpl;
            }
            return string;
        }
        String strSubstring = string.substring(0, matchResultFind$default.getRange().getFirst());
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        String strU = u(StringsKt.trimEnd((CharSequence) strSubstring).toString());
        if (strU.length() != 0) {
            return strU + "\n" + code;
        }
        try {
            Result.Companion companion3 = Result.INSTANCE;
            StringCompanionObject stringCompanionObject2 = StringCompanionObject.INSTANCE;
            String str2 = String.format(string, Arrays.copyOf(new Object[]{code}, 1));
            Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
            strM4889constructorimpl2 = Result.m4889constructorimpl(str2);
        } catch (Throwable th2) {
            Result.Companion companion4 = Result.INSTANCE;
            strM4889constructorimpl2 = Result.m4889constructorimpl(ResultKt.createFailure(th2));
        }
        if (!Result.m4895isFailureimpl(strM4889constructorimpl2)) {
            string = strM4889constructorimpl2;
        }
        return string;
    }

    public final Bitmap p(Context context, ShareImageModel model) {
        return BitmapFactory.decodeResource(context.getResources(), model.getPreviewPlaceholderRes());
    }

    public final float q(WatchFaceView watchFaceView, Proto.DeviceInfo deviceInfo) throws Resources.NotFoundException {
        int i = zuo.a.c(deviceInfo) ? com.heytap.health.watch.watchface.R$dimen.watch_face_flyer_id_container_size : com.heytap.health.watch.watchface.R$dimen.watch_face_base_watch_face_view_bg_width;
        TypedValue typedValue = new TypedValue();
        watchFaceView.getResources().getValue(i, typedValue, true);
        if (typedValue.type == 5) {
            return TypedValue.complexToFloat(typedValue.data);
        }
        return 176.0f;
    }

    public final String r(Context context, long timeMillis) {
        char[] dateFormatOrder = DateFormat.getDateFormatOrder(context);
        Intrinsics.checkNotNullExpressionValue(dateFormatOrder, "getDateFormatOrder(...)");
        Locale locale = context.getResources().getConfiguration().getLocales().get(0);
        Intrinsics.checkNotNullExpressionValue(locale, "get(...)");
        return t(dateFormatOrder, locale, timeMillis);
    }

    @NotNull
    public final String t(@NotNull char[] order, @NotNull Locale locale, long timeMillis) {
        Intrinsics.checkNotNullParameter(order, "order");
        Intrinsics.checkNotNullParameter(locale, "locale");
        if (timeMillis < MediaPeriodQueue.INITIAL_RENDERER_POSITION_OFFSET_US) {
            timeMillis *= 1000;
        }
        String str = new SimpleDateFormat(ArraysKt.joinToString$default(order, (CharSequence) ".", (CharSequence) null, (CharSequence) null, 0, (CharSequence) null, new Function1() { // from class: com.oplus.aiunit.vision.ldi
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return odi.s(((Character) obj).charValue());
            }
        }, 30, (Object) null), locale).format(new Date(timeMillis));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final String u(String str) {
        ArrayList arrayList = new ArrayList(str.length());
        for (int i = 0; i < str.length(); i++) {
            arrayList.add(Character.valueOf(str.charAt(i)));
        }
        return CollectionsKt.joinToString$default(arrayList, "\u2060", null, null, 0, null, null, 62, null);
    }
}
