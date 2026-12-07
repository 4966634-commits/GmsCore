package com.heytap.health.watchpair.setting;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceScreen;
import androidx.preference.TwoStatePreference;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.card.COUICardInstructionPreference;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.picker.COUINumberPicker;
import com.coui.appcompat.picker.COUITimeLimitPicker;
import com.coui.appcompat.preference.COUICheckBoxPreference;
import com.coui.appcompat.preference.COUICheckedLinearLayout;
import com.coui.appcompat.preference.COUIInputPreference;
import com.coui.appcompat.preference.COUIListPreference;
import com.coui.appcompat.preference.COUIMarkPreference;
import com.coui.appcompat.preference.COUIMarkWithDividerPreference;
import com.coui.appcompat.preference.COUIMenuPreference;
import com.coui.appcompat.preference.COUIPreferenceCategory;
import com.coui.appcompat.preference.COUIPreferenceFragment;
import com.coui.appcompat.preference.COUISwitchWithDividerPreference;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.heytap.health.watchpair.setting.OobeUiPrefFragment;
import com.heytap.sporthealth.blib.helper.DialogCOUIPreference;
import com.heytap.sporthealth.blib.helper.HCOUIJumpPreference;
import com.heytap.sporthealth.blib.helper.HCOUIPreference;
import com.heytap.sporthealth.blib.helper.HCOUIPreferenceCategory;
import com.heytap.sporthealth.blib.helper.HCOUISwitchLoadingPreference;
import com.heytap.sporthealth.blib.helper.HCOUISwitchPreference;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.oplus.aiunit.vision.blo;
import com.oplus.aiunit.vision.w0h;
import com.platform.account.webview.constant.Constants;
import com.support.appcompat.R$attr;
import java.util.Calendar;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b&\u0018\u0000 42\u00020\u00012\u00020\u00022\u00020\u0003:\u00015B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J#\u0010\u000b\u001a\u00020\n2\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ+\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0005J!\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0015\u001a\u00020\u00112\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0013\u0010\u0019\u001a\u00020\n*\u00020\u0018H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u0013\u0010\u001c\u001a\u00020\n*\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJD\u0010%\u001a\u00020\n*\u00020\u001b2\u0006\u0010\u001e\u001a\u00020\b2\u0019\b\u0002\u0010\"\u001a\u0013\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\n0\u001f¢\u0006\u0002\b!2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\n0#H\u0007¢\u0006\u0004\b%\u0010&J`\u0010,\u001a\u00020\n*\u00020\u001b2\n\b\u0002\u0010'\u001a\u0004\u0018\u00010\b2\u0010\b\u0002\u0010(\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010#2\u0006\u0010)\u001a\u00020\b2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020\n0#2\u0019\b\u0002\u0010+\u001a\u0013\u0012\u0004\u0012\u00020 \u0012\u0004\u0012\u00020\n0\u001f¢\u0006\u0002\b!¢\u0006\u0004\b,\u0010-J=\u00102\u001a\u00020\n*\u00020\u001b2\u0006\u0010.\u001a\u00020\b2\f\u0010/\u001a\b\u0012\u0004\u0012\u00020\n0#2\u0006\u00100\u001a\u00020\b2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\n0#¢\u0006\u0004\b2\u00103¨\u00066"}, d2 = {"Lcom/heytap/health/watchpair/setting/OobeUiPrefFragment;", "Lcom/coui/appcompat/preference/COUIPreferenceFragment;", "Lcom/heytap/sporthealth/blib/helper/ViewDsl;", "Lcom/heytap/sporthealth/blib/helper/PrefDsl;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "rootKey", "", "onCreatePreferences", "(Landroid/os/Bundle;Ljava/lang/String;)V", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", TtmlNode.RUBY_CONTAINER, "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", Constants.JS_ACTION_ON_RESUME, "view", "onViewCreated", "(Landroid/view/View;Landroid/os/Bundle;)V", "Landroidx/preference/PreferenceScreen;", "F0", "(Landroidx/preference/PreferenceScreen;)V", "Landroid/widget/FrameLayout;", "B0", "(Landroid/widget/FrameLayout;)V", "text", "Lkotlin/Function1;", "Lcom/coui/appcompat/button/COUIButton;", "Lkotlin/ExtensionFunctionType;", "more", "Lkotlin/Function0;", com.heytap.accessory.constant.Constants.EXTRA_INTENT_ACTION, "G0", "(Landroid/widget/FrameLayout;Ljava/lang/String;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "textLeft", "actionLeft", "textRight", "actionRight", "rightMore", "Z0", "(Landroid/widget/FrameLayout;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "textPrimary", "actionPrimary", "textSecondary", "actionSecondary", "R0", "(Landroid/widget/FrameLayout;Ljava/lang/String;Lkotlin/jvm/functions/Function0;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V", "k", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nOobeUiPrefFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 OobeUiPrefFragment.kt\ncom/heytap/health/watchpair/setting/OobeUiPrefFragment\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 View.kt\nandroidx/core/view/ViewKt\n+ 4 ViewExt.kt\ncom/heytap/health/base/utils/ViewExtKt\n*L\n1#1,185:1\n1#2:186\n157#3,8:187\n47#4,2:195\n47#4,2:197\n47#4,2:199\n47#4,2:201\n47#4,2:203\n*S KotlinDebug\n*F\n+ 1 OobeUiPrefFragment.kt\ncom/heytap/health/watchpair/setting/OobeUiPrefFragment\n*L\n62#1:187,8\n95#1:195,2\n124#1:197,2\n134#1:199,2\n160#1:201,2\n171#1:203,2\n*E\n"})
/* loaded from: classes2.dex */
public abstract class OobeUiPrefFragment extends COUIPreferenceFragment implements ViewDsl, PrefDsl {

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0011\u0010\t\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\b\u0010\u0006R\u0011\u0010\u000b\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\n\u0010\u0006R\u0011\u0010\r\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\f\u0010\u0006¨\u0006\u000e"}, d2 = {"Lcom/heytap/health/watchpair/setting/OobeUiPrefFragment$a;", "", "<init>", "()V", "", "c", "()I", "paddingHSingle", "b", "paddingHDouble", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "paddingHBottom", "d", "paddingTop", "device_pair_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    /* renamed from: com.heytap.health.watchpair.setting.OobeUiPrefFragment$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public final int a() {
            return w0h.b(24.0f);
        }

        public final int b() {
            return w0h.b(16.0f);
        }

        public final int c() {
            return w0h.b(32.0f);
        }

        public final int d() {
            return w0h.b(16.0f);
        }

        public Companion() {
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\ncom/heytap/health/base/utils/ViewExtKt$setAntiShakeClickListener$2\n+ 2 OobeUiPrefFragment.kt\ncom/heytap/health/watchpair/setting/OobeUiPrefFragment\n*L\n1#1,71:1\n95#2:72\n*E\n"})
    public static final class b implements View.OnClickListener {
        public final /* synthetic */ Function0 i;

        public b(Function0 function0) {
            this.i = function0;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Intrinsics.checkNotNull(view);
            this.i.invoke();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\ncom/heytap/health/base/utils/ViewExtKt$setAntiShakeClickListener$2\n+ 2 OobeUiPrefFragment.kt\ncom/heytap/health/watchpair/setting/OobeUiPrefFragment\n*L\n1#1,71:1\n160#2:72\n*E\n"})
    public static final class c implements View.OnClickListener {
        public final /* synthetic */ Function0 i;

        public c(Function0 function0) {
            this.i = function0;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Intrinsics.checkNotNull(view);
            this.i.invoke();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\ncom/heytap/health/base/utils/ViewExtKt$setAntiShakeClickListener$2\n+ 2 OobeUiPrefFragment.kt\ncom/heytap/health/watchpair/setting/OobeUiPrefFragment\n*L\n1#1,71:1\n171#2:72\n*E\n"})
    public static final class d implements View.OnClickListener {
        public final /* synthetic */ Function0 i;

        public d(Function0 function0) {
            this.i = function0;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Intrinsics.checkNotNull(view);
            this.i.invoke();
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\ncom/heytap/health/base/utils/ViewExtKt$setAntiShakeClickListener$2\n+ 2 OobeUiPrefFragment.kt\ncom/heytap/health/watchpair/setting/OobeUiPrefFragment\n*L\n1#1,71:1\n124#2:72\n*E\n"})
    public static final class e implements View.OnClickListener {
        public final /* synthetic */ Function0 i;

        public e(Function0 function0) {
            this.i = function0;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Intrinsics.checkNotNull(view);
            Function0 function0 = this.i;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nViewExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ViewExt.kt\ncom/heytap/health/base/utils/ViewExtKt$setAntiShakeClickListener$2\n+ 2 OobeUiPrefFragment.kt\ncom/heytap/health/watchpair/setting/OobeUiPrefFragment\n*L\n1#1,71:1\n134#2:72\n*E\n"})
    public static final class f implements View.OnClickListener {
        public final /* synthetic */ Function0 i;

        public f(Function0 function0) {
            this.i = function0;
        }

        @Override // android.view.View.OnClickListener
        public final void onClick(View view) {
            Intrinsics.checkNotNull(view);
            this.i.invoke();
        }
    }

    public static final Unit D0(OobeUiPrefFragment oobeUiPrefFragment, PreferenceScreen screen) {
        Intrinsics.checkNotNullParameter(screen, "$this$screen");
        oobeUiPrefFragment.F0(screen);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void H0(OobeUiPrefFragment oobeUiPrefFragment, FrameLayout frameLayout, String str, Function1 function1, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: singleButton");
        }
        if ((i & 2) != 0) {
            function1 = new Function1() { // from class: com.oplus.aiunit.vision.nld
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return OobeUiPrefFragment.I0((COUIButton) obj2);
                }
            };
        }
        oobeUiPrefFragment.G0(frameLayout, str, function1, function0);
    }

    public static final Unit I0(COUIButton cOUIButton) {
        Intrinsics.checkNotNullParameter(cOUIButton, "<this>");
        return Unit.INSTANCE;
    }

    public static final Unit L0(final OobeUiPrefFragment oobeUiPrefFragment, final String str, final Function1 function1, final Function0 function0, COUICheckedLinearLayout row) {
        Intrinsics.checkNotNullParameter(row, "$this$row");
        row.setClipToPadding(false);
        Companion companion = INSTANCE;
        oobeUiPrefFragment.pading(row, companion.c(), companion.d(), companion.c(), companion.a());
        oobeUiPrefFragment.button(row, new Function1() { // from class: com.oplus.aiunit.vision.cld
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OobeUiPrefFragment.M0(str, function1, oobeUiPrefFragment, function0, (COUIButton) obj);
            }
        });
        ViewDsl.w5(oobeUiPrefFragment, row, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.dld
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OobeUiPrefFragment.Q0((FrameLayout.LayoutParams) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit M0(String str, Function1 function1, OobeUiPrefFragment oobeUiPrefFragment, Function0 function0, COUIButton button) {
        Intrinsics.checkNotNullParameter(button, "$this$button");
        button.setText(str);
        function1.invoke(button);
        blo.a(button, new b(function0));
        ViewDsl.I1(oobeUiPrefFragment, button, 0, w0h.b(44.0f), new Function1() { // from class: com.oplus.aiunit.vision.kld
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OobeUiPrefFragment.P0((LinearLayout.LayoutParams) obj);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit P0(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.weight = 1.0f;
        return Unit.INSTANCE;
    }

    public static final Unit Q0(FrameLayout.LayoutParams frameLayoutParam) {
        Intrinsics.checkNotNullParameter(frameLayoutParam, "$this$frameLayoutParam");
        frameLayoutParam.gravity = 81;
        return Unit.INSTANCE;
    }

    public static final Unit S0(final OobeUiPrefFragment oobeUiPrefFragment, final String str, final Function0 function0, final String str2, final Function0 function02, COUICheckedLinearLayout column) {
        Intrinsics.checkNotNullParameter(column, "$this$column");
        column.setClipToPadding(false);
        final int iB = w0h.b(44.0f);
        oobeUiPrefFragment.button(column, new Function1() { // from class: com.oplus.aiunit.vision.qld
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OobeUiPrefFragment.T0(str, oobeUiPrefFragment, iB, function0, (COUIButton) obj);
            }
        });
        oobeUiPrefFragment.textView(column, new Function1() { // from class: com.oplus.aiunit.vision.rld
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OobeUiPrefFragment.V0(str2, oobeUiPrefFragment, iB, function02, (TextView) obj);
            }
        });
        ViewDsl.w5(oobeUiPrefFragment, column, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.sld
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OobeUiPrefFragment.X0((FrameLayout.LayoutParams) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit T0(String str, OobeUiPrefFragment oobeUiPrefFragment, int i, Function0 function0, COUIButton button) {
        Intrinsics.checkNotNullParameter(button, "$this$button");
        button.setText(str);
        blo.a(button, new c(function0));
        oobeUiPrefFragment.linearParam(button, -1, i, new Function1() { // from class: com.oplus.aiunit.vision.hld
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OobeUiPrefFragment.U0((LinearLayout.LayoutParams) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit U0(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        Companion companion = INSTANCE;
        linearParam.leftMargin = companion.c();
        linearParam.rightMargin = companion.c();
        return Unit.INSTANCE;
    }

    public static final Unit V0(String str, OobeUiPrefFragment oobeUiPrefFragment, int i, Function0 function0, TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "$this$textView");
        textView.setText(str);
        oobeUiPrefFragment.preferenceTitleStyle(textView, Float.valueOf(16.0f));
        Context contextRequireContext = oobeUiPrefFragment.requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        textView.setTextColor(oobeUiPrefFragment.themeColor(contextRequireContext));
        textView.setGravity(17);
        blo.a(textView, new d(function0));
        oobeUiPrefFragment.linearParam(textView, -1, i, new Function1() { // from class: com.oplus.aiunit.vision.tld
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OobeUiPrefFragment.W0((LinearLayout.LayoutParams) obj);
            }
        });
        return Unit.INSTANCE;
    }

    public static final Unit W0(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.topMargin = w0h.b(12.0f);
        Companion companion = INSTANCE;
        linearParam.leftMargin = companion.c();
        linearParam.rightMargin = companion.c();
        linearParam.bottomMargin = companion.a();
        return Unit.INSTANCE;
    }

    public static final Unit X0(FrameLayout.LayoutParams frameLayoutParam) {
        Intrinsics.checkNotNullParameter(frameLayoutParam, "$this$frameLayoutParam");
        frameLayoutParam.gravity = 81;
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void a1(OobeUiPrefFragment oobeUiPrefFragment, FrameLayout frameLayout, String str, Function0 function0, String str2, Function0 function02, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: twoButtons");
        }
        if ((i & 1) != 0) {
            str = null;
        }
        if ((i & 2) != 0) {
            function0 = null;
        }
        if ((i & 16) != 0) {
            function1 = new Function1() { // from class: com.oplus.aiunit.vision.mld
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return OobeUiPrefFragment.k1((COUIButton) obj2);
                }
            };
        }
        oobeUiPrefFragment.Z0(frameLayout, str, function0, str2, function02, function1);
    }

    public static final Unit b1(final OobeUiPrefFragment oobeUiPrefFragment, final String str, final Function0 function0, final String str2, final Function1 function1, final Function0 function02, COUICheckedLinearLayout row) {
        Intrinsics.checkNotNullParameter(row, "$this$row");
        row.setClipToPadding(false);
        Companion companion = INSTANCE;
        oobeUiPrefFragment.pading(row, companion.b(), companion.d(), companion.b(), companion.a());
        if (!TextUtils.isEmpty(str)) {
            oobeUiPrefFragment.button(row, R$attr.couiButtonColorfulWhiteStyle, new Function1() { // from class: com.oplus.aiunit.vision.eld
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return OobeUiPrefFragment.c1(str, oobeUiPrefFragment, function0, (COUIButton) obj);
                }
            });
        }
        oobeUiPrefFragment.button(row, new Function1() { // from class: com.oplus.aiunit.vision.fld
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OobeUiPrefFragment.f1(str2, function1, oobeUiPrefFragment, function02, (COUIButton) obj);
            }
        });
        ViewDsl.w5(oobeUiPrefFragment, row, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.gld
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OobeUiPrefFragment.j1((FrameLayout.LayoutParams) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    public static final Unit c1(String str, OobeUiPrefFragment oobeUiPrefFragment, Function0 function0, COUIButton button) {
        Intrinsics.checkNotNullParameter(button, "$this$button");
        button.setText(str);
        blo.a(button, new e(function0));
        ViewDsl.I1(oobeUiPrefFragment, button, 0, w0h.b(44.0f), new Function1() { // from class: com.oplus.aiunit.vision.ild
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OobeUiPrefFragment.e1((LinearLayout.LayoutParams) obj);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit e1(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.weight = 1.0f;
        linearParam.rightMargin = w0h.b(8.0f);
        return Unit.INSTANCE;
    }

    public static final Unit f1(String str, Function1 function1, OobeUiPrefFragment oobeUiPrefFragment, Function0 function0, COUIButton button) {
        Intrinsics.checkNotNullParameter(button, "$this$button");
        button.setText(str);
        function1.invoke(button);
        blo.a(button, new f(function0));
        ViewDsl.I1(oobeUiPrefFragment, button, 0, w0h.b(44.0f), new Function1() { // from class: com.oplus.aiunit.vision.jld
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OobeUiPrefFragment.i1((LinearLayout.LayoutParams) obj);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    public static final Unit i1(LinearLayout.LayoutParams linearParam) {
        Intrinsics.checkNotNullParameter(linearParam, "$this$linearParam");
        linearParam.weight = 1.0f;
        return Unit.INSTANCE;
    }

    public static final Unit j1(FrameLayout.LayoutParams frameLayoutParam) {
        Intrinsics.checkNotNullParameter(frameLayoutParam, "$this$frameLayoutParam");
        frameLayoutParam.gravity = 81;
        return Unit.INSTANCE;
    }

    public static final Unit k1(COUIButton cOUIButton) {
        Intrinsics.checkNotNullParameter(cOUIButton, "<this>");
        return Unit.INSTANCE;
    }

    public void B0(@NotNull FrameLayout frameLayout) {
        Intrinsics.checkNotNullParameter(frameLayout, "<this>");
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void E1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super COUIMenuPreference, Unit> function1) {
        super.E1(cOUIPreferenceCategory, str, z, function1);
    }

    public abstract void F0(@NotNull PreferenceScreen preferenceScreen);

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void F1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super COUICardInstructionPreference, Unit> function1) {
        super.F1(cOUIPreferenceCategory, str, z, function1);
    }

    @SuppressLint({"ClickableViewAccessibility"})
    public final void G0(@NotNull FrameLayout frameLayout, @NotNull final String text, @NotNull final Function1<? super COUIButton, Unit> more, @NotNull final Function0<Unit> action) {
        Intrinsics.checkNotNullParameter(frameLayout, "<this>");
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(more, "more");
        Intrinsics.checkNotNullParameter(action, "action");
        ViewDsl.B8(this, frameLayout, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.old
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OobeUiPrefFragment.L0(this.i, text, more, action, (COUICheckedLinearLayout) obj);
            }
        }, 3, null);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void G7(@NotNull PreferenceScreen preferenceScreen, boolean z, @NotNull String str) {
        super.G7(preferenceScreen, z, str);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void H6(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super DialogCOUIPreference, Unit> function1) {
        super.H6(cOUIPreferenceCategory, str, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void I2(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super HCOUISwitchPreference, Unit> function1) {
        super.I2(cOUIPreferenceCategory, str, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void I3(@NotNull PreferenceScreen preferenceScreen, boolean z, boolean z2, @NotNull CharSequence charSequence) {
        super.I3(preferenceScreen, z, z2, charSequence);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void M7(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, @NotNull Function1<? super COUINumberPicker, Unit> function1, boolean z, @NotNull Function1<? super DialogCOUIPreference, Unit> function12) {
        super.M7(cOUIPreferenceCategory, str, function1, z, function12);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void P1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, boolean z, @NotNull Function1<? super HCOUIJumpPreference, Unit> function1) {
        super.P1(cOUIPreferenceCategory, z, function1);
    }

    public final void R0(@NotNull FrameLayout frameLayout, @NotNull final String textPrimary, @NotNull final Function0<Unit> actionPrimary, @NotNull final String textSecondary, @NotNull final Function0<Unit> actionSecondary) {
        Intrinsics.checkNotNullParameter(frameLayout, "<this>");
        Intrinsics.checkNotNullParameter(textPrimary, "textPrimary");
        Intrinsics.checkNotNullParameter(actionPrimary, "actionPrimary");
        Intrinsics.checkNotNullParameter(textSecondary, "textSecondary");
        Intrinsics.checkNotNullParameter(actionSecondary, "actionSecondary");
        ViewDsl.E0(this, frameLayout, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.lld
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OobeUiPrefFragment.S0(this.i, textPrimary, actionPrimary, textSecondary, actionSecondary, (COUICheckedLinearLayout) obj);
            }
        }, 3, null);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void V9(@NotNull TwoStatePreference twoStatePreference, @NotNull Function2<? super Boolean, ? super Continuation<? super Unit>, ? extends Object> function2) {
        super.V9(twoStatePreference, function2);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void W2(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, boolean z, boolean z2, @NotNull Function1<? super HCOUIPreference, Unit> function1) {
        super.W2(cOUIPreferenceCategory, z, z2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void Y8(@NotNull PreferenceFragmentCompat preferenceFragmentCompat, boolean z, @NotNull Function1<? super PreferenceScreen, Unit> function1) {
        super.Y8(preferenceFragmentCompat, z, function1);
    }

    public final void Z0(@NotNull FrameLayout frameLayout, @Nullable final String str, @Nullable final Function0<Unit> function0, @NotNull final String textRight, @NotNull final Function0<Unit> actionRight, @NotNull final Function1<? super COUIButton, Unit> rightMore) {
        Intrinsics.checkNotNullParameter(frameLayout, "<this>");
        Intrinsics.checkNotNullParameter(textRight, "textRight");
        Intrinsics.checkNotNullParameter(actionRight, "actionRight");
        Intrinsics.checkNotNullParameter(rightMore, "rightMore");
        ViewDsl.B8(this, frameLayout, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.pld
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OobeUiPrefFragment.b1(this.i, str, function0, textRight, rightMore, actionRight, (COUICheckedLinearLayout) obj);
            }
        }, 3, null);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void b7(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, @NotNull Function0<Pair<Integer, Integer>> function0, int i, @Nullable Function0<Pair<Integer, Integer>> function02, @Nullable Function0<Pair<Integer, Integer>> function03, @NotNull Function1<? super COUITimeLimitPicker, Unit> function1, boolean z, @NotNull Function1<? super DialogCOUIPreference, Unit> function12) {
        super.b7(cOUIPreferenceCategory, str, function0, i, function02, function03, function1, z, function12);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void background(@NotNull T t, @NotNull GradientDrawable.Orientation orientation, @ColorInt @NotNull int[] iArr, @NotNull Function1<? super GradientDrawable, Unit> function1) {
        super.background(t, orientation, iArr, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @SuppressLint({"AutoDispose", "CheckResult"})
    public void bottomButton(@NotNull FrameLayout frameLayout, @NotNull LiveData<String> liveData, @Nullable LiveData<Boolean> liveData2, @Nullable LiveData<Boolean> liveData3, @NotNull Function0<Unit> function0) {
        super.bottomButton(frameLayout, liveData, liveData2, liveData3, function0);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public <T extends ViewGroup> FrameLayout box(@NotNull T t, int i, int i2, @NotNull Function1<? super FrameLayout, Unit> function1) {
        return super.box(t, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void button(@NotNull T t, int i, @NotNull Function1<? super COUIButton, Unit> function1) {
        super.button(t, i, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public <T extends ViewGroup> COUICheckBox checkBox(@NotNull T t, int i, @NotNull Function1<? super COUICheckBox, Unit> function1) {
        return super.checkBox(t, i, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void column(@NotNull T t, int i, int i2, @NotNull Function1<? super COUICheckedLinearLayout, Unit> function1) {
        super.column(t, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void d1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super COUICheckBoxPreference, Unit> function1) {
        super.d1(cOUIPreferenceCategory, str, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void d7(@NotNull PreferenceScreen preferenceScreen, boolean z, @NotNull Function1<? super HCOUIPreferenceCategory, Unit> function1) {
        super.d7(preferenceScreen, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public FrameLayout.LayoutParams frameLayoutParam(@NotNull View view, int i, int i2, @NotNull Function1<? super FrameLayout.LayoutParams, Unit> function1) {
        return super.frameLayoutParam(view, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void h1(@NotNull PreferenceGroup preferenceGroup, int i, boolean z, @NotNull Function1<? super ViewGroup, Unit> function1) {
        super.h1(preferenceGroup, i, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void icon(@NotNull ViewGroup viewGroup, @NotNull Function1<? super ImageView, Unit> function1) {
        super.icon(viewGroup, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void l6(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super COUISwitchWithDividerPreference, Unit> function1) {
        super.l6(cOUIPreferenceCategory, str, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public LinearLayout.LayoutParams linearParam(@NotNull View view, int i, int i2, @NotNull Function1<? super LinearLayout.LayoutParams, Unit> function1) {
        return super.linearParam(view, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void linearlayout(@NotNull T t, int i, int i2, float f2, @NotNull Function1<? super LinearLayout, Unit> function1) {
        super.linearlayout(t, i, i2, f2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void loading(@NotNull T t, int i, @NotNull Function1<? super COUICompProgressIndicator, Unit> function1) {
        super.loading(t, i, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void m6(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super COUIListPreference, Unit> function1) {
        super.m6(cOUIPreferenceCategory, str, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void m7(@NotNull Preference preference, @NotNull Function1<? super Preference, Unit> function1) {
        super.m7(preference, function1);
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat
    public void onCreatePreferences(@Nullable Bundle savedInstanceState, @Nullable String rootKey) {
        setPreferenceScreen(getPreferenceManager().createPreferenceScreen(requireContext()));
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewOnCreateView = super.onCreateView(inflater, container, savedInstanceState);
        Intrinsics.checkNotNullExpressionValue(viewOnCreateView, "onCreateView(...)");
        FrameLayout frameLayout = new FrameLayout(requireContext());
        frameLayout.setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        frameLayout.addView(viewOnCreateView, new FrameLayout.LayoutParams(-1, -1));
        FrameLayout frameLayout2 = new FrameLayout(frameLayout.getContext());
        B0(frameLayout2);
        frameLayout.addView(frameLayout2, -1, -1);
        return frameLayout;
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        getListView().setNestedScrollingEnabled(false);
        RecyclerView listView = getListView();
        Intrinsics.checkNotNullExpressionValue(listView, "getListView(...)");
        listView.setPadding(listView.getPaddingLeft(), listView.getPaddingTop(), listView.getPaddingRight(), w0h.b(160.0f));
        getListView().setBackgroundColor(0);
        getListView().setClipToPadding(false);
    }

    @Override // com.coui.appcompat.preference.COUIPreferenceFragment, androidx.preference.PreferenceFragmentCompat, androidx.fragment.app.Fragment
    public void onViewCreated(@NotNull View view, @Nullable Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, savedInstanceState);
        Y8(this, false, new Function1() { // from class: com.oplus.aiunit.vision.bld
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return OobeUiPrefFragment.D0(this.i, (PreferenceScreen) obj);
            }
        });
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void pading(@NotNull T t, int i, int i2) {
        super.pading(t, i, i2);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void preferenceSummaryStyle(@NotNull TextView textView, @Nullable Float f2) {
        super.preferenceSummaryStyle(textView, f2);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void preferenceTitleStyle(@NotNull TextView textView, @Nullable Float f2) {
        super.preferenceTitleStyle(textView, f2);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void r5(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, @NotNull Calendar calendar, boolean z, @NotNull Function1<? super DialogCOUIPreference, Unit> function1) {
        super.r5(cOUIPreferenceCategory, str, calendar, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void row(@NotNull T t, int i, int i2, @NotNull Function1<? super COUICheckedLinearLayout, Unit> function1) {
        super.row(t, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void showCOUIAlertDialog(@NotNull Activity activity, @NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull Function1<? super COUIAlertDialogBuilder, Unit> function1) throws Resources.NotFoundException {
        super.showCOUIAlertDialog(activity, str, str2, str3, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void spacer(@NotNull T t, int i, int i2, int i3, @Nullable ViewGroup.LayoutParams layoutParams) {
        super.spacer(t, i, i2, i3, layoutParams);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public TextView textView(@NotNull ViewGroup viewGroup, @NotNull Function1<? super TextView, Unit> function1) {
        return super.textView(viewGroup, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public int themeBgColor(@NotNull Context context) {
        return super.themeBgColor(context);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public int themeColor(@NotNull Context context) {
        return super.themeColor(context);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public Function1<COUIAlertDialogBuilder, Unit> timeLimitPickerCreater(@NotNull Function0<Pair<Integer, Integer>> function0, int i, @Nullable Function0<Pair<Integer, Integer>> function02, @Nullable Function0<Pair<Integer, Integer>> function03, @NotNull CharSequence charSequence, @NotNull Function1<? super String, Unit> function1, @NotNull Function1<? super String, Unit> function12) {
        return super.timeLimitPickerCreater(function0, i, function02, function03, charSequence, function1, function12);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void v9(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, boolean z, @NotNull Function1<? super COUIMarkWithDividerPreference, Unit> function1) {
        super.v9(cOUIPreferenceCategory, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public Function1<COUIAlertDialogBuilder, Unit> valuePickerCreater(@NotNull Function1<? super COUINumberPicker, Unit> function1, @NotNull CharSequence charSequence, @NotNull Function1<Object, Unit> function12, @NotNull Function1<Object, Unit> function13) {
        return super.valuePickerCreater(function1, charSequence, function12, function13);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public View view(@NotNull ViewGroup viewGroup, int i, int i2, @NotNull Function0<? extends View> function0) {
        return super.view(viewGroup, i, i2, function0);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void w1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, boolean z, @NotNull Function1<? super COUIMarkPreference, Unit> function1) {
        super.w1(cOUIPreferenceCategory, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void x1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, boolean z, @NotNull Function1<? super COUIInputPreference, Unit> function1) {
        super.x1(cOUIPreferenceCategory, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    @Nullable
    public PrefDsl.LayoutPreference x3(@NotNull PreferenceGroup preferenceGroup, int i, boolean z, boolean z2, @NotNull Function1<? super LinearLayout, Unit> function1) {
        return super.x3(preferenceGroup, i, z, z2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.PrefDsl
    public void z0(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String str, boolean z, @NotNull Function1<? super HCOUISwitchLoadingPreference, Unit> function1) {
        super.z0(cOUIPreferenceCategory, str, z, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void button(@NotNull T t, @NotNull Function1<? super COUIButton, Unit> function1) {
        super.button(t, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void pading(@NotNull T t, int i, int i2, int i3, int i4) {
        super.pading(t, i, i2, i3, i4);
    }
}
