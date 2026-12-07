package com.heytap.sporthealth.blib.helper;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.preference.DialogPreference;
import androidx.preference.Preference;
import androidx.preference.PreferenceFragmentCompat;
import androidx.preference.PreferenceGroup;
import androidx.preference.PreferenceScreen;
import androidx.preference.PreferenceViewHolder;
import androidx.preference.TwoStatePreference;
import com.coui.appcompat.card.COUICardInstructionPreference;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.picker.COUINumberPicker;
import com.coui.appcompat.picker.COUITimeLimitPicker;
import com.coui.appcompat.picker.COUITimePicker;
import com.coui.appcompat.preference.COUICheckBoxPreference;
import com.coui.appcompat.preference.COUIInputPreference;
import com.coui.appcompat.preference.COUIListPreference;
import com.coui.appcompat.preference.COUIMarkPreference;
import com.coui.appcompat.preference.COUIMarkWithDividerPreference;
import com.coui.appcompat.preference.COUIMenuPreference;
import com.coui.appcompat.preference.COUIPagerFooterPreference;
import com.coui.appcompat.preference.COUIPreference;
import com.coui.appcompat.preference.COUIPreferenceCategory;
import com.coui.appcompat.preference.COUISwitchWithDividerPreference;
import com.google.android.material.timepicker.TimeModel;
import com.heytap.accessory.constant.Constants;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.health.ui.R$layout;
import com.heytap.sporthealth.blib.helper.DialogCOUIPreference;
import com.heytap.sporthealth.blib.helper.PrefDsl;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.t8n;
import java.util.Arrays;
import java.util.Calendar;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000ø\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\bf\u0018\u00002\u00020\u0001:\u0001fJ6\u0010\n\u001a\u00020\u0007*\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b\n\u0010\u000bJ6\u0010\u000e\u001a\u00020\u0007*\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJB\u0010\u0014\u001a\u00020\u0007*\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\f\u001a\u00020\u00032\u0019\b\u0002\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b\u0014\u0010\u0015JN\u0010\u0019\u001a\u0004\u0018\u00010\u0018*\u00020\u00102\b\b\u0002\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\u0019\b\u0002\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ@\u0010\u001f\u001a\u00020\u0007*\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\f\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020\u001e\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b\u001f\u0010 J@\u0010\"\u001a\u00020\u0007*\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\f\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020!\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b\"\u0010 J@\u0010$\u001a\u00020\u0007*\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\f\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b$\u0010 J6\u0010&\u001a\u00020\u0007*\u00020\u001b2\b\b\u0002\u0010\f\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b&\u0010'J6\u0010)\u001a\u00020\u0007*\u00020\u001b2\b\b\u0002\u0010\f\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b)\u0010'J6\u0010+\u001a\u00020\u0007*\u00020\u001b2\b\b\u0002\u0010\f\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020*\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b+\u0010'J>\u0010-\u001a\u00020\u0007*\u00020\u001b2\u0006\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\f\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020,\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b-\u0010 J@\u0010/\u001a\u00020\u0007*\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\f\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b/\u0010 JJ\u00102\u001a\u00020\u0007*\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u00101\u001a\u0002002\b\b\u0002\u0010\f\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b2\u00103J»\u0001\u0010<\u001a\u00020\u0007*\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\u0018\u00106\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001105042\b\b\u0002\u00107\u001a\u00020\u00112\u001c\b\u0002\u00108\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001105\u0018\u0001042\u001c\b\u0002\u00109\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u00020\u001105\u0018\u0001042\u0019\b\u0002\u0010;\u001a\u0013\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b2\b\b\u0002\u0010\f\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b<\u0010=JY\u0010?\u001a\u00020\u0007*\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\u0017\u0010;\u001a\u0013\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\b2\b\b\u0002\u0010\f\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020.\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\b?\u0010@J@\u0010C\u001a\u00020\u0007*\u00020\u001b2\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010A\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020B\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\bC\u0010DJ6\u0010F\u001a\u00020\u0007*\u00020\u001b2\b\b\u0002\u0010\f\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020E\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\bF\u0010'J/\u0010J\u001a\u00020\u0007*\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010G\u001a\u00020\u00032\u0006\u0010I\u001a\u00020HH\u0016¢\u0006\u0004\bJ\u0010KJ%\u0010M\u001a\u00020\u0007*\u00020\u00062\b\b\u0002\u0010\f\u001a\u00020\u00032\u0006\u0010L\u001a\u00020\u001cH\u0016¢\u0006\u0004\bM\u0010NJ@\u0010P\u001a\u00020\u0007*\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\f\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020O\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\bP\u0010 J@\u0010R\u001a\u00020\u0007*\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\f\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020Q\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\bR\u0010 J@\u0010T\u001a\u00020\u0007*\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u001c2\b\b\u0002\u0010\f\u001a\u00020\u00032\u0017\u0010\t\u001a\u0013\u0012\u0004\u0012\u00020S\u0012\u0004\u0012\u00020\u00070\u0005¢\u0006\u0002\b\bH\u0016¢\u0006\u0004\bT\u0010 J'\u0010W\u001a\u00020\u0007*\u00020U2\u0012\u0010V\u001a\u000e\u0012\u0004\u0012\u00020U\u0012\u0004\u0012\u00020\u00070\u0005H\u0016¢\u0006\u0004\bW\u0010XJ'\u0010[\u001a\u00020\u0007*\u00020U2\u0012\u0010Z\u001a\u000e\u0012\u0004\u0012\u00020Y\u0012\u0004\u0012\u00020\u00070\u0005H\u0016¢\u0006\u0004\b[\u0010XJ\u0013\u0010\\\u001a\u00020\u0011*\u00020YH\u0016¢\u0006\u0004\b\\\u0010]J7\u0010b\u001a\u00020\u0007*\u00020^2\"\u0010a\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070`\u0012\u0006\u0012\u0004\u0018\u00010Y0_H\u0016¢\u0006\u0004\bb\u0010cJ7\u0010d\u001a\u00020\u0007*\u00020*2\"\u0010a\u001a\u001e\b\u0001\u0012\u0004\u0012\u00020\u0003\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070`\u0012\u0006\u0012\u0004\u0018\u00010Y0_H\u0016¢\u0006\u0004\bd\u0010e¨\u0006gÀ\u0006\u0003"}, d2 = {"Lcom/heytap/sporthealth/blib/helper/PrefDsl;", "Lcom/heytap/sporthealth/blib/helper/ViewDsl;", "Landroidx/preference/PreferenceFragmentCompat;", "", "header", "Lkotlin/Function1;", "Landroidx/preference/PreferenceScreen;", "", "Lkotlin/ExtensionFunctionType;", DataCollection.CONTENT, "Y8", "(Landroidx/preference/PreferenceFragmentCompat;ZLkotlin/jvm/functions/Function1;)V", "show", "Lcom/heytap/sporthealth/blib/helper/HCOUIPreferenceCategory;", "d7", "(Landroidx/preference/PreferenceScreen;ZLkotlin/jvm/functions/Function1;)V", "Landroidx/preference/PreferenceGroup;", "", TtmlNode.TAG_LAYOUT, "Landroid/view/ViewGroup;", "h1", "(Landroidx/preference/PreferenceGroup;IZLkotlin/jvm/functions/Function1;)V", "stable", "Landroid/widget/LinearLayout;", "Lcom/heytap/sporthealth/blib/helper/PrefDsl$LayoutPreference;", "x3", "(Landroidx/preference/PreferenceGroup;IZZLkotlin/jvm/functions/Function1;)Lcom/heytap/sporthealth/blib/helper/PrefDsl$LayoutPreference;", "Lcom/coui/appcompat/preference/COUIPreferenceCategory;", "", "key", "Lcom/heytap/sporthealth/blib/helper/HCOUISwitchPreference;", "I2", "(Lcom/coui/appcompat/preference/COUIPreferenceCategory;Ljava/lang/String;ZLkotlin/jvm/functions/Function1;)V", "Lcom/heytap/sporthealth/blib/helper/HCOUISwitchLoadingPreference;", "z0", "Lcom/coui/appcompat/preference/COUISwitchWithDividerPreference;", "l6", "Lcom/heytap/sporthealth/blib/helper/HCOUIJumpPreference;", "P1", "(Lcom/coui/appcompat/preference/COUIPreferenceCategory;ZLkotlin/jvm/functions/Function1;)V", "Lcom/coui/appcompat/preference/COUIMarkPreference;", "w1", "Lcom/coui/appcompat/preference/COUIMarkWithDividerPreference;", "v9", "Lcom/coui/appcompat/preference/COUIListPreference;", "m6", "Lcom/heytap/sporthealth/blib/helper/DialogCOUIPreference;", "H6", "Ljava/util/Calendar;", "defaultCalendar", "r5", "(Lcom/coui/appcompat/preference/COUIPreferenceCategory;Ljava/lang/String;Ljava/util/Calendar;ZLkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "Lkotlin/Pair;", "currentTime", "minuteStep", "coerceAtLeast", "coerceAtMost", "Lcom/coui/appcompat/picker/COUITimeLimitPicker;", "picker", "b7", "(Lcom/coui/appcompat/preference/COUIPreferenceCategory;Ljava/lang/String;Lkotlin/jvm/functions/Function0;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;)V", "Lcom/coui/appcompat/picker/COUINumberPicker;", "M7", "(Lcom/coui/appcompat/preference/COUIPreferenceCategory;Ljava/lang/String;Lkotlin/jvm/functions/Function1;ZLkotlin/jvm/functions/Function1;)V", "useImageView", "Lcom/heytap/sporthealth/blib/helper/HCOUIPreference;", "W2", "(Lcom/coui/appcompat/preference/COUIPreferenceCategory;ZZLkotlin/jvm/functions/Function1;)V", "Lcom/coui/appcompat/preference/COUIInputPreference;", "x1", "isEnableClickSpan", "", "sequence", "I3", "(Landroidx/preference/PreferenceScreen;ZZLjava/lang/CharSequence;)V", TypedValues.Custom.S_STRING, "G7", "(Landroidx/preference/PreferenceScreen;ZLjava/lang/String;)V", "Lcom/coui/appcompat/preference/COUICheckBoxPreference;", "d1", "Lcom/coui/appcompat/preference/COUIMenuPreference;", "E1", "Lcom/coui/appcompat/card/COUICardInstructionPreference;", "F1", "Landroidx/preference/Preference;", "click", "m7", "(Landroidx/preference/Preference;Lkotlin/jvm/functions/Function1;)V", "", "change", "s4", "N0", "(Ljava/lang/Object;)I", "Landroidx/preference/TwoStatePreference;", "Lkotlin/Function2;", "Lkotlin/coroutines/Continuation;", Constants.EXTRA_INTENT_ACTION, "V9", "(Landroidx/preference/TwoStatePreference;Lkotlin/jvm/functions/Function2;)V", "z3", "(Lcom/coui/appcompat/preference/COUIMarkWithDividerPreference;Lkotlin/jvm/functions/Function2;)V", "LayoutPreference", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nPreferenceDSL.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreferenceDSL.kt\ncom/heytap/sporthealth/blib/helper/PrefDsl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n*L\n1#1,1524:1\n97#1,2:1525\n97#1,2:1527\n97#1,2:1529\n97#1,2:1531\n97#1,2:1533\n97#1,2:1535\n97#1,2:1537\n97#1,2:1539\n97#1,2:1542\n97#1,2:1544\n97#1,2:1546\n97#1,2:1548\n97#1,2:1550\n97#1,2:1552\n97#1,2:1554\n97#1,2:1556\n1#2:1541\n200#3:1558\n200#3:1559\n200#3:1560\n*S KotlinDebug\n*F\n+ 1 PreferenceDSL.kt\ncom/heytap/sporthealth/blib/helper/PrefDsl\n*L\n269#1:1525,2\n302#1:1527,2\n322#1:1529,2\n353#1:1531,2\n380#1:1533,2\n397#1:1535,2\n429#1:1537,2\n465#1:1539,2\n484#1:1542,2\n804#1:1544,2\n818#1:1546,2\n922#1:1548,2\n940#1:1550,2\n983#1:1552,2\n1016#1:1554,2\n1053#1:1556,2\n1145#1:1558\n1154#1:1559\n1184#1:1560\n*E\n"})
/* loaded from: classes10.dex */
public interface PrefDsl extends ViewDsl {

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0011\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0015\u001a\u00020\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R5\u0010\u001f\u001a\u0015\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\b\u0018\u00010\u0016¢\u0006\u0002\b\u00188\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001e¨\u0006 "}, d2 = {"Lcom/heytap/sporthealth/blib/helper/PrefDsl$LayoutPreference;", "Lcom/coui/appcompat/preference/COUIPreference;", "Landroid/content/Context;", "context", "<init>", "(Landroid/content/Context;)V", "Landroidx/preference/PreferenceViewHolder;", "holder", "", "onBindViewHolder", "(Landroidx/preference/PreferenceViewHolder;)V", "", "Z", "getDslView", "()Z", "q", "(Z)V", "dslView", "d0", "getLayoutStable", "u", "layoutStable", "Lkotlin/Function1;", "Landroid/view/ViewGroup;", "Lkotlin/ExtensionFunctionType;", "e0", "Lkotlin/jvm/functions/Function1;", "getHolderContent", "()Lkotlin/jvm/functions/Function1;", "r", "(Lkotlin/jvm/functions/Function1;)V", "holderContent", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SourceDebugExtension({"SMAP\nPreferenceDSL.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PreferenceDSL.kt\ncom/heytap/sporthealth/blib/helper/PrefDsl$LayoutPreference\n+ 2 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n*L\n1#1,1524:1\n49#2:1525\n*S KotlinDebug\n*F\n+ 1 PreferenceDSL.kt\ncom/heytap/sporthealth/blib/helper/PrefDsl$LayoutPreference\n*L\n232#1:1525\n*E\n"})
    public static final class LayoutPreference extends COUIPreference {

        /* renamed from: Z, reason: from kotlin metadata */
        public boolean dslView;

        /* renamed from: d0, reason: from kotlin metadata */
        public boolean layoutStable;

        /* renamed from: e0, reason: from kotlin metadata */
        @Nullable
        public Function1<? super ViewGroup, Unit> holderContent;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public LayoutPreference(@NotNull Context context) {
            super(context);
            Intrinsics.checkNotNullParameter(context, "context");
            this.holderContent = new Function1() { // from class: com.oplus.aiunit.vision.bue
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PrefDsl.LayoutPreference.p((ViewGroup) obj);
                }
            };
        }

        public static final Unit p(ViewGroup viewGroup) {
            Intrinsics.checkNotNullParameter(viewGroup, "<this>");
            return Unit.INSTANCE;
        }

        @Override // com.coui.appcompat.preference.COUIPreference, androidx.preference.Preference
        public void onBindViewHolder(@NotNull PreferenceViewHolder holder) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(holder, "holder");
            super.onBindViewHolder(holder);
            Function1<? super ViewGroup, Unit> function1 = this.holderContent;
            if (function1 != null) {
                View view = holder.itemView;
                Intrinsics.checkNotNull(view, "null cannot be cast to non-null type android.view.ViewGroup");
                ViewGroup viewGroup = (ViewGroup) view;
                if (this.dslView && !this.layoutStable && viewGroup.getChildCount() != 0) {
                    viewGroup.removeAllViews();
                }
                function1.invoke(viewGroup);
                if (this.layoutStable) {
                    this.holderContent = null;
                }
            }
        }

        public final void q(boolean z) {
            this.dslView = z;
        }

        public final void r(@Nullable Function1<? super ViewGroup, Unit> function1) {
            this.holderContent = function1;
        }

        public final void u(boolean z) {
            this.layoutStable = z;
        }
    }

    static /* synthetic */ void A4(PrefDsl prefDsl, COUIPreferenceCategory cOUIPreferenceCategory, boolean z, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: input");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        prefDsl.x1(cOUIPreferenceCategory, z, function1);
    }

    static Unit A9(Function1 function1, final Calendar calendar, final DialogCOUIPreference dialog) {
        Intrinsics.checkNotNullParameter(dialog, "$this$dialog");
        dialog.K(new Function2() { // from class: com.oplus.aiunit.vision.zte
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PrefDsl.e9(calendar, dialog, (DialogPreference) obj, (COUIAlertDialogBuilder) obj2);
            }
        });
        function1.invoke(dialog);
        return Unit.INSTANCE;
    }

    static boolean B5(Function1 function1, Preference preference) {
        Intrinsics.checkNotNull(preference);
        function1.invoke(preference);
        return true;
    }

    static /* synthetic */ void F5(PrefDsl prefDsl, COUIPreferenceCategory cOUIPreferenceCategory, boolean z, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: jump");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        prefDsl.P1(cOUIPreferenceCategory, z, function1);
    }

    static /* synthetic */ void F9(PrefDsl prefDsl, COUIPreferenceCategory cOUIPreferenceCategory, String str, boolean z, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: switchLoading");
        }
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            z = true;
        }
        prefDsl.z0(cOUIPreferenceCategory, str, z, function1);
    }

    static Unit G5(LinearLayout linearLayout) {
        Intrinsics.checkNotNullParameter(linearLayout, "<this>");
        return Unit.INSTANCE;
    }

    static void H4(DialogPreference dialogPreference, Ref.LongRef longRef, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        Preference.OnPreferenceChangeListener onPreferenceChangeListener = dialogPreference.getOnPreferenceChangeListener();
        if (onPreferenceChangeListener != null) {
            onPreferenceChangeListener.onPreferenceChange(dialogPreference, Long.valueOf(longRef.element));
        }
    }

    static Unit J9(COUITimeLimitPicker cOUITimeLimitPicker) {
        Intrinsics.checkNotNullParameter(cOUITimeLimitPicker, "<this>");
        return Unit.INSTANCE;
    }

    static void M1(Ref.ObjectRef objectRef, DialogPreference dialogPreference, DialogInterface dialogInterface, int i) {
        Preference.OnPreferenceChangeListener onPreferenceChangeListener;
        dialogInterface.dismiss();
        if (t8n.b((CharSequence) objectRef.element) || (onPreferenceChangeListener = dialogPreference.getOnPreferenceChangeListener()) == null) {
            return;
        }
        onPreferenceChangeListener.onPreferenceChange(dialogPreference, objectRef.element);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void N6(PrefDsl prefDsl, PreferenceGroup preferenceGroup, int i, boolean z, Function1 function1, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: layout");
        }
        if ((i2 & 1) != 0) {
            i = R$layout.lib_ui_layout_preference;
        }
        if ((i2 & 2) != 0) {
            z = true;
        }
        if ((i2 & 4) != 0) {
            function1 = new Function1() { // from class: com.oplus.aiunit.vision.fte
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return PrefDsl.v4((ViewGroup) obj2);
                }
            };
        }
        prefDsl.h1(preferenceGroup, i, z, function1);
    }

    static /* synthetic */ void N7(PrefDsl prefDsl, COUIPreferenceCategory cOUIPreferenceCategory, String str, boolean z, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: switchWithDivider");
        }
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            z = true;
        }
        prefDsl.l6(cOUIPreferenceCategory, str, z, function1);
    }

    static void N9(Ref.IntRef intRef, DialogCOUIPreference dialogCOUIPreference, COUINumberPicker cOUINumberPicker, int i, int i2) {
        intRef.element = i2;
        dialogCOUIPreference.B().invoke(Integer.valueOf(intRef.element));
    }

    static void O1(Ref.IntRef intRef, COUINumberPicker cOUINumberPicker, int i, Ref.IntRef intRef2, int i2, int i3, int i4) {
        if (i4 == intRef.element) {
            cOUINumberPicker.setMinValue(0);
            cOUINumberPicker.setMaxValue(i);
        } else if (i4 == intRef2.element) {
            cOUINumberPicker.setMinValue(i2);
            cOUINumberPicker.setMaxValue(i3);
        } else {
            cOUINumberPicker.setMinValue(0);
            cOUINumberPicker.setMaxValue(i3);
        }
    }

    static Unit P5(Function1 function1, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        viewGroup.setClickable(false);
        LinearLayout linearLayout = (LinearLayout) viewGroup;
        linearLayout.setOrientation(1);
        linearLayout.setGravity(16);
        function1.invoke(linearLayout);
        return Unit.INSTANCE;
    }

    static Unit P6(Function0 function0, Function0 function02, final int i, Function0 function03, Function1 function1, final DialogCOUIPreference dialogCOUIPreference, final DialogPreference dialogPreference, COUIAlertDialogBuilder it) {
        Pair pair;
        Pair pair2;
        Intrinsics.checkNotNullParameter(dialogPreference, "<this>");
        Intrinsics.checkNotNullParameter(it, "it");
        COUITimeLimitPicker cOUITimeLimitPicker = new COUITimeLimitPicker(dialogPreference.getContext());
        cOUITimeLimitPicker.setTextVisibility(false);
        cOUITimeLimitPicker.setIs24HourView(Boolean.TRUE);
        Pair pair3 = (Pair) function0.invoke();
        int iIntValue = ((Number) pair3.component1()).intValue();
        int iIntValue2 = ((Number) pair3.component2()).intValue();
        if (function02 == null || (pair = (Pair) function02.invoke()) == null) {
            pair = TuplesKt.to(0, Integer.valueOf(-i));
        }
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = ((Number) pair.component1()).intValue();
        int iIntValue3 = ((Number) pair.component2()).intValue();
        if (function03 == null || (pair2 = (Pair) function03.invoke()) == null) {
            pair2 = TuplesKt.to(23, Integer.valueOf(i + 59));
        }
        final Ref.IntRef intRef2 = new Ref.IntRef();
        intRef2.element = ((Number) pair2.component1()).intValue();
        int iIntValue4 = ((Number) pair2.component2()).intValue();
        int i2 = iIntValue3 + i;
        if (i2 > 59) {
            intRef.element++;
            i2 = 0;
        }
        int i3 = iIntValue4 - i;
        if (i3 < 0) {
            intRef2.element--;
            i3 = 59;
        }
        final int i4 = 59 / i;
        cOUITimeLimitPicker.getHourSpinner().setWrapSelectorWheel(false);
        cOUITimeLimitPicker.getHourSpinner().setMinValue(intRef.element);
        cOUITimeLimitPicker.getHourSpinner().setMaxValue(intRef2.element);
        final COUINumberPicker minuteSpinner = cOUITimeLimitPicker.getMinuteSpinner();
        minuteSpinner.setWrapSelectorWheel(false);
        cOUITimeLimitPicker.setCurrentHour(Integer.valueOf(iIntValue));
        cOUITimeLimitPicker.setCurrentMinute(Integer.valueOf(iIntValue2 / i));
        minuteSpinner.setFormatter(new COUINumberPicker.c() { // from class: com.oplus.aiunit.vision.ote
            @Override // com.coui.appcompat.picker.COUINumberPicker.c
            public final String a(int i5) {
                return PrefDsl.m1(i, i5);
            }
        });
        final int i5 = i2 / i;
        final int i6 = i3 / i;
        O1(intRef2, minuteSpinner, i6, intRef, i5, i4, iIntValue);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        final COUITimeLimitPicker.i iVar = new COUITimeLimitPicker.i() { // from class: com.oplus.aiunit.vision.pte
            @Override // com.coui.appcompat.picker.COUITimeLimitPicker.i
            public final void a(COUITimeLimitPicker cOUITimeLimitPicker2, int i7, int i8) {
                PrefDsl.u6(i, objectRef, dialogCOUIPreference, cOUITimeLimitPicker2, i7, i8);
            }
        };
        if (function02 == null && function03 == null) {
            cOUITimeLimitPicker.setOnTimeChangedListener(iVar);
        } else {
            cOUITimeLimitPicker.setOnTimeChangedListener(new COUITimeLimitPicker.i() { // from class: com.oplus.aiunit.vision.rte
                @Override // com.coui.appcompat.picker.COUITimeLimitPicker.i
                public final void a(COUITimeLimitPicker cOUITimeLimitPicker2, int i7, int i8) {
                    PrefDsl.o8(iVar, minuteSpinner, intRef2, i6, intRef, i5, i4, cOUITimeLimitPicker2, i7, i8);
                }
            });
        }
        function1.invoke(cOUITimeLimitPicker);
        it.setView(cOUITimeLimitPicker);
        it.setPositiveButton(dialogPreference.getPositiveButtonText(), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.ste
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i7) {
                PrefDsl.M1(objectRef, dialogPreference, dialogInterface, i7);
            }
        });
        return Unit.INSTANCE;
    }

    static /* synthetic */ void R8(PrefDsl prefDsl, COUIPreferenceCategory cOUIPreferenceCategory, String str, boolean z, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkBox");
        }
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            z = true;
        }
        prefDsl.d1(cOUIPreferenceCategory, str, z, function1);
    }

    static Unit S3(Function1 function1, final Function0 function0, final Function0 function02, final int i, final Function0 function03, final Function1 function12, final DialogCOUIPreference dialog) {
        Intrinsics.checkNotNullParameter(dialog, "$this$dialog");
        dialog.K(new Function2() { // from class: com.oplus.aiunit.vision.nte
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PrefDsl.P6(function0, function02, i, function03, function12, dialog, (DialogPreference) obj, (COUIAlertDialogBuilder) obj2);
            }
        });
        function1.invoke(dialog);
        return Unit.INSTANCE;
    }

    static /* synthetic */ void T3(PrefDsl prefDsl, COUIPreferenceCategory cOUIPreferenceCategory, boolean z, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: mark");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        prefDsl.w1(cOUIPreferenceCategory, z, function1);
    }

    static /* synthetic */ LayoutPreference W5(PrefDsl prefDsl, PreferenceGroup preferenceGroup, int i, boolean z, boolean z2, Function1 function1, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: layoutDsl");
        }
        if ((i2 & 1) != 0) {
            i = R$layout.lib_ui_layout_preference;
        }
        int i3 = i;
        if ((i2 & 2) != 0) {
            z = false;
        }
        boolean z3 = z;
        if ((i2 & 4) != 0) {
            z2 = true;
        }
        boolean z4 = z2;
        if ((i2 & 8) != 0) {
            function1 = new Function1() { // from class: com.oplus.aiunit.vision.qte
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return PrefDsl.G5((LinearLayout) obj2);
                }
            };
        }
        return prefDsl.x3(preferenceGroup, i3, z3, z4, function1);
    }

    static void X9(DialogPreference dialogPreference, Ref.IntRef intRef, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        Preference.OnPreferenceChangeListener onPreferenceChangeListener = dialogPreference.getOnPreferenceChangeListener();
        if (onPreferenceChangeListener != null) {
            onPreferenceChangeListener.onPreferenceChange(dialogPreference, Integer.valueOf(intRef.element));
        }
    }

    static /* synthetic */ void Z6(PrefDsl prefDsl, COUIPreferenceCategory cOUIPreferenceCategory, boolean z, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: markWithDivider");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        prefDsl.v9(cOUIPreferenceCategory, z, function1);
    }

    static /* synthetic */ void b6(PrefDsl prefDsl, COUIPreferenceCategory cOUIPreferenceCategory, String str, Calendar calendar, boolean z, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: timePicker");
        }
        if ((i & 1) != 0) {
            str = "";
        }
        String str2 = str;
        if ((i & 2) != 0) {
            calendar = Calendar.getInstance();
            Intrinsics.checkNotNullExpressionValue(calendar, "getInstance(...)");
        }
        Calendar calendar2 = calendar;
        if ((i & 4) != 0) {
            z = true;
        }
        prefDsl.r5(cOUIPreferenceCategory, str2, calendar2, z, function1);
    }

    static /* synthetic */ void b8(PrefDsl prefDsl, PreferenceFragmentCompat preferenceFragmentCompat, boolean z, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: screen");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        prefDsl.Y8(preferenceFragmentCompat, z, function1);
    }

    static /* synthetic */ void c5(PrefDsl prefDsl, PreferenceScreen preferenceScreen, boolean z, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: category");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        prefDsl.d7(preferenceScreen, z, function1);
    }

    static void c7(Ref.LongRef longRef, DialogCOUIPreference dialogCOUIPreference, View view, Calendar calendar) {
        longRef.element = calendar.getTimeInMillis();
        dialogCOUIPreference.B().invoke(Long.valueOf(longRef.element));
    }

    static /* synthetic */ void d6(PrefDsl prefDsl, COUIPreferenceCategory cOUIPreferenceCategory, String str, boolean z, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: singleSelect");
        }
        if ((i & 2) != 0) {
            z = true;
        }
        prefDsl.m6(cOUIPreferenceCategory, str, z, function1);
    }

    static /* synthetic */ void e5(PrefDsl prefDsl, COUIPreferenceCategory cOUIPreferenceCategory, String str, Function0 function0, int i, Function0 function02, Function0 function03, Function1 function1, boolean z, Function1 function12, int i2, Object obj) {
        boolean z2;
        PrefDsl prefDsl2;
        COUIPreferenceCategory cOUIPreferenceCategory2;
        Function0 function04;
        Function1 function13;
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: timeLimitPicker");
        }
        if ((i2 & 1) != 0) {
            str = "";
        }
        String str2 = str;
        int i3 = (i2 & 4) != 0 ? 1 : i;
        Function0 function05 = (i2 & 8) != 0 ? null : function02;
        Function0 function06 = (i2 & 16) != 0 ? null : function03;
        Function1 function14 = (i2 & 32) != 0 ? new Function1() { // from class: com.oplus.aiunit.vision.hte
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj2) {
                return PrefDsl.J9((COUITimeLimitPicker) obj2);
            }
        } : function1;
        if ((i2 & 64) != 0) {
            z2 = true;
            cOUIPreferenceCategory2 = cOUIPreferenceCategory;
            function04 = function0;
            function13 = function12;
            prefDsl2 = prefDsl;
        } else {
            z2 = z;
            prefDsl2 = prefDsl;
            cOUIPreferenceCategory2 = cOUIPreferenceCategory;
            function04 = function0;
            function13 = function12;
        }
        prefDsl2.b7(cOUIPreferenceCategory2, str2, function04, i3, function05, function06, function14, z2, function13);
    }

    static Unit e9(Calendar calendar, final DialogCOUIPreference dialogCOUIPreference, final DialogPreference dialogPreference, COUIAlertDialogBuilder it) {
        Intrinsics.checkNotNullParameter(dialogPreference, "<this>");
        Intrinsics.checkNotNullParameter(it, "it");
        final Ref.LongRef longRef = new Ref.LongRef();
        longRef.element = calendar.getTimeInMillis();
        COUITimePicker cOUITimePicker = new COUITimePicker(dialogPreference.getContext());
        cOUITimePicker.setOnTimeChangeListener(new COUITimePicker.j() { // from class: com.oplus.aiunit.vision.ite
            @Override // com.coui.appcompat.picker.COUITimePicker.j
            public final void a(View view, Calendar calendar2) {
                PrefDsl.c7(longRef, dialogCOUIPreference, view, calendar2);
            }
        });
        cOUITimePicker.setTimePicker(calendar);
        it.setView(cOUITimePicker);
        it.setPositiveButton(dialogPreference.getPositiveButtonText(), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.jte
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PrefDsl.H4(dialogPreference, longRef, dialogInterface, i);
            }
        });
        return Unit.INSTANCE;
    }

    static /* synthetic */ void f8(PrefDsl prefDsl, PreferenceScreen preferenceScreen, boolean z, boolean z2, CharSequence charSequence, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: footer");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        prefDsl.I3(preferenceScreen, z, z2, charSequence);
    }

    static /* synthetic */ void l1(PrefDsl prefDsl, PreferenceScreen preferenceScreen, boolean z, String str, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: footer");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        prefDsl.G7(preferenceScreen, z, str);
    }

    static String m1(int i, int i2) {
        return d3d.h(i2 * i, 2);
    }

    static /* synthetic */ void o6(PrefDsl prefDsl, COUIPreferenceCategory cOUIPreferenceCategory, String str, boolean z, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: menu");
        }
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            z = true;
        }
        prefDsl.E1(cOUIPreferenceCategory, str, z, function1);
    }

    static void o8(COUITimeLimitPicker.i iVar, COUINumberPicker cOUINumberPicker, Ref.IntRef intRef, int i, Ref.IntRef intRef2, int i2, int i3, COUITimeLimitPicker cOUITimeLimitPicker, int i4, int i5) {
        O1(intRef, cOUINumberPicker, i, intRef2, i2, i3, i4);
        iVar.a(cOUITimeLimitPicker, i4, cOUINumberPicker.getValue());
    }

    static boolean p8(Ref.LongRef longRef, Function1 function1, Preference preference, Object obj) {
        if (System.currentTimeMillis() - longRef.element <= 666) {
            return true;
        }
        Intrinsics.checkNotNull(obj);
        function1.invoke(obj);
        longRef.element = System.currentTimeMillis();
        return true;
    }

    static boolean q2(TwoStatePreference twoStatePreference, Function2 function2, Preference preference, Object obj) {
        Context context = twoStatePreference.getContext();
        if (!(context instanceof AppCompatActivity)) {
            context = null;
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        Intrinsics.checkNotNull(appCompatActivity);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(appCompatActivity), null, null, new PrefDsl$onClickSuspend$1$1(function2, obj, null), 3, null);
        return false;
    }

    static /* synthetic */ void r3(PrefDsl prefDsl, COUIPreferenceCategory cOUIPreferenceCategory, String str, boolean z, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: switch");
        }
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            z = true;
        }
        prefDsl.I2(cOUIPreferenceCategory, str, z, function1);
    }

    static /* synthetic */ void s6(PrefDsl prefDsl, COUIPreferenceCategory cOUIPreferenceCategory, String str, Function1 function1, boolean z, Function1 function12, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: valuePicker");
        }
        if ((i & 1) != 0) {
            str = "";
        }
        String str2 = str;
        if ((i & 4) != 0) {
            z = true;
        }
        prefDsl.M7(cOUIPreferenceCategory, str2, function1, z, function12);
    }

    static /* synthetic */ void u2(PrefDsl prefDsl, COUIPreferenceCategory cOUIPreferenceCategory, String str, boolean z, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: instruction");
        }
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            z = true;
        }
        prefDsl.F1(cOUIPreferenceCategory, str, z, function1);
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [T, java.lang.String] */
    static void u6(int i, Ref.ObjectRef objectRef, DialogCOUIPreference dialogCOUIPreference, COUITimeLimitPicker cOUITimeLimitPicker, int i2, int i3) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Locale locale = Locale.US;
        String str = String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String str2 = String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(i3 * i)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        objectRef.element = str + ":" + str2;
        dialogCOUIPreference.B().invoke(objectRef.element);
    }

    static Unit v0(Function1 function1, final DialogCOUIPreference dialogCOUIPreference, final DialogPreference dialogPreference, COUIAlertDialogBuilder it) {
        Intrinsics.checkNotNullParameter(dialogPreference, "<this>");
        Intrinsics.checkNotNullParameter(it, "it");
        COUINumberPicker cOUINumberPicker = new COUINumberPicker(dialogPreference.getContext());
        cOUINumberPicker.setHasBackground(true);
        cOUINumberPicker.setUnitText("");
        function1.invoke(cOUINumberPicker);
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = cOUINumberPicker.getValue();
        cOUINumberPicker.setOnValueChangedListener(new COUINumberPicker.f() { // from class: com.oplus.aiunit.vision.kte
            @Override // com.coui.appcompat.picker.COUINumberPicker.f
            public final void a(COUINumberPicker cOUINumberPicker2, int i, int i2) {
                PrefDsl.N9(intRef, dialogCOUIPreference, cOUINumberPicker2, i, i2);
            }
        });
        it.setView(cOUINumberPicker);
        it.setPositiveButton(dialogPreference.getPositiveButtonText(), new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.lte
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                PrefDsl.X9(dialogPreference, intRef, dialogInterface, i);
            }
        });
        return Unit.INSTANCE;
    }

    static Unit v4(ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        return Unit.INSTANCE;
    }

    static /* synthetic */ void w6(PrefDsl prefDsl, COUIPreferenceCategory cOUIPreferenceCategory, boolean z, boolean z2, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: text");
        }
        if ((i & 1) != 0) {
            z = true;
        }
        if ((i & 2) != 0) {
            z2 = false;
        }
        prefDsl.W2(cOUIPreferenceCategory, z, z2, function1);
    }

    static boolean y3(COUIMarkWithDividerPreference cOUIMarkWithDividerPreference, Function2 function2, Preference preference, Object obj) {
        Context context = cOUIMarkWithDividerPreference.getContext();
        if (!(context instanceof AppCompatActivity)) {
            context = null;
        }
        AppCompatActivity appCompatActivity = (AppCompatActivity) context;
        Intrinsics.checkNotNull(appCompatActivity);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(appCompatActivity), null, null, new PrefDsl$onMarkClickSuspend$1$1(function2, obj, null), 3, null);
        return false;
    }

    static /* synthetic */ void y5(PrefDsl prefDsl, COUIPreferenceCategory cOUIPreferenceCategory, String str, boolean z, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: dialog");
        }
        if ((i & 1) != 0) {
            str = "";
        }
        if ((i & 2) != 0) {
            z = true;
        }
        prefDsl.H6(cOUIPreferenceCategory, str, z, function1);
    }

    static Unit z7(Function1 function1, final Function1 function12, final DialogCOUIPreference dialog) {
        Intrinsics.checkNotNullParameter(dialog, "$this$dialog");
        dialog.K(new Function2() { // from class: com.oplus.aiunit.vision.yte
            @Override // kotlin.jvm.functions.Function2
            public final Object invoke(Object obj, Object obj2) {
                return PrefDsl.v0(function12, dialog, (DialogPreference) obj, (COUIAlertDialogBuilder) obj2);
            }
        });
        function1.invoke(dialog);
        return Unit.INSTANCE;
    }

    default void E1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String key, boolean z, @NotNull Function1<? super COUIMenuPreference, Unit> content) {
        Intrinsics.checkNotNullParameter(cOUIPreferenceCategory, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(content, "content");
        if (z) {
            COUIMenuPreference cOUIMenuPreference = new COUIMenuPreference(cOUIPreferenceCategory.getContext());
            cOUIMenuPreference.setKey(key);
            cOUIMenuPreference.setPersistent(false);
            cOUIPreferenceCategory.addPreference(cOUIMenuPreference);
            content.invoke(cOUIMenuPreference);
        }
    }

    default void F1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String key, boolean z, @NotNull Function1<? super COUICardInstructionPreference, Unit> content) {
        Intrinsics.checkNotNullParameter(cOUIPreferenceCategory, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(content, "content");
        if (z) {
            Context context = cOUIPreferenceCategory.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            COUICardInstructionPreference cOUICardInstructionPreference = new COUICardInstructionPreference(context, null, 0, 0, 14, null);
            cOUICardInstructionPreference.setKey(key);
            cOUICardInstructionPreference.setPersistent(false);
            cOUIPreferenceCategory.addPreference(cOUICardInstructionPreference);
            content.invoke(cOUICardInstructionPreference);
        }
    }

    default void G7(@NotNull PreferenceScreen preferenceScreen, boolean z, @NotNull String string) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        Intrinsics.checkNotNullParameter(string, "string");
        I3(preferenceScreen, z, false, string);
    }

    default void H6(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String key, boolean z, @NotNull Function1<? super DialogCOUIPreference, Unit> content) {
        Intrinsics.checkNotNullParameter(cOUIPreferenceCategory, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(content, "content");
        if (z) {
            Context context = cOUIPreferenceCategory.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            DialogCOUIPreference dialogCOUIPreference = new DialogCOUIPreference(context);
            dialogCOUIPreference.setKey(key);
            cOUIPreferenceCategory.addPreference(dialogCOUIPreference);
            content.invoke(dialogCOUIPreference);
        }
    }

    default void I2(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String key, boolean z, @NotNull Function1<? super HCOUISwitchPreference, Unit> content) {
        Intrinsics.checkNotNullParameter(cOUIPreferenceCategory, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(content, "content");
        if (z) {
            Context context = cOUIPreferenceCategory.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            HCOUISwitchPreference hCOUISwitchPreference = new HCOUISwitchPreference(context);
            hCOUISwitchPreference.setKey(key);
            hCOUISwitchPreference.setPersistent(false);
            cOUIPreferenceCategory.addPreference(hCOUISwitchPreference);
            content.invoke(hCOUISwitchPreference);
        }
    }

    default void I3(@NotNull PreferenceScreen preferenceScreen, boolean z, boolean z2, @NotNull CharSequence sequence) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        Intrinsics.checkNotNullParameter(sequence, "sequence");
        if (z) {
            COUIPagerFooterPreference cOUIPagerFooterPreference = new COUIPagerFooterPreference(preferenceScreen.getContext(), null);
            cOUIPagerFooterPreference.setSummary(sequence);
            cOUIPagerFooterPreference.f(z2);
            cOUIPagerFooterPreference.setPersistent(false);
            preferenceScreen.addPreference(cOUIPagerFooterPreference);
        }
    }

    default void M7(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String key, @NotNull final Function1<? super COUINumberPicker, Unit> picker, boolean z, @NotNull final Function1<? super DialogCOUIPreference, Unit> content) {
        Intrinsics.checkNotNullParameter(cOUIPreferenceCategory, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(picker, "picker");
        Intrinsics.checkNotNullParameter(content, "content");
        if (z) {
            y5(this, cOUIPreferenceCategory, key, false, new Function1() { // from class: com.oplus.aiunit.vision.tte
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PrefDsl.z7(content, picker, (DialogCOUIPreference) obj);
                }
            }, 2, null);
        }
    }

    default int N0(@NotNull Object obj) {
        Intrinsics.checkNotNullParameter(obj, "<this>");
        return Integer.parseInt(obj.toString());
    }

    default void P1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, boolean z, @NotNull Function1<? super HCOUIJumpPreference, Unit> content) {
        Intrinsics.checkNotNullParameter(cOUIPreferenceCategory, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        if (z) {
            Context context = cOUIPreferenceCategory.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            HCOUIJumpPreference hCOUIJumpPreference = new HCOUIJumpPreference(context);
            cOUIPreferenceCategory.addPreference(hCOUIJumpPreference);
            content.invoke(hCOUIJumpPreference);
        }
    }

    default void V9(@NotNull final TwoStatePreference twoStatePreference, @NotNull final Function2<? super Boolean, ? super Continuation<? super Unit>, ? extends Object> action) {
        Intrinsics.checkNotNullParameter(twoStatePreference, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        twoStatePreference.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.oplus.aiunit.vision.ute
            @Override // androidx.preference.Preference.OnPreferenceChangeListener
            public final boolean onPreferenceChange(Preference preference, Object obj) {
                return PrefDsl.q2(twoStatePreference, action, preference, obj);
            }
        });
    }

    default void W2(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, boolean z, boolean z2, @NotNull Function1<? super HCOUIPreference, Unit> content) {
        Intrinsics.checkNotNullParameter(cOUIPreferenceCategory, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        if (z) {
            Context context = cOUIPreferenceCategory.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            HCOUIPreference hCOUIPreference = new HCOUIPreference(context, z2);
            cOUIPreferenceCategory.addPreference(hCOUIPreference);
            content.invoke(hCOUIPreference);
        }
    }

    default void Y8(@NotNull PreferenceFragmentCompat preferenceFragmentCompat, boolean z, @NotNull Function1<? super PreferenceScreen, Unit> content) {
        Intrinsics.checkNotNullParameter(preferenceFragmentCompat, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        preferenceFragmentCompat.setPreferenceScreen(preferenceFragmentCompat.getPreferenceManager().createPreferenceScreen(preferenceFragmentCompat.getContext()));
        PreferenceScreen preferenceScreen = preferenceFragmentCompat.getPreferenceScreen();
        if (z) {
            Intrinsics.checkNotNull(preferenceScreen);
            N6(this, preferenceScreen, R$layout.lib_ui_preference_header, false, null, 6, null);
        }
        content.invoke(preferenceScreen);
    }

    default void b7(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String key, @NotNull final Function0<Pair<Integer, Integer>> currentTime, final int i, @Nullable final Function0<Pair<Integer, Integer>> function0, @Nullable final Function0<Pair<Integer, Integer>> function02, @NotNull final Function1<? super COUITimeLimitPicker, Unit> picker, boolean z, @NotNull final Function1<? super DialogCOUIPreference, Unit> content) {
        Intrinsics.checkNotNullParameter(cOUIPreferenceCategory, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(currentTime, "currentTime");
        Intrinsics.checkNotNullParameter(picker, "picker");
        Intrinsics.checkNotNullParameter(content, "content");
        if (z) {
            y5(this, cOUIPreferenceCategory, key, false, new Function1() { // from class: com.oplus.aiunit.vision.mte
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PrefDsl.S3(content, currentTime, function0, i, function02, picker, (DialogCOUIPreference) obj);
                }
            }, 2, null);
        }
    }

    default void d1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String key, boolean z, @NotNull Function1<? super COUICheckBoxPreference, Unit> content) {
        Intrinsics.checkNotNullParameter(cOUIPreferenceCategory, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(content, "content");
        if (z) {
            COUICheckBoxPreference cOUICheckBoxPreference = new COUICheckBoxPreference(cOUIPreferenceCategory.getContext(), null);
            cOUICheckBoxPreference.setKey(key);
            cOUICheckBoxPreference.setPersistent(false);
            cOUIPreferenceCategory.addPreference(cOUICheckBoxPreference);
            content.invoke(cOUICheckBoxPreference);
        }
    }

    default void d7(@NotNull PreferenceScreen preferenceScreen, boolean z, @NotNull Function1<? super HCOUIPreferenceCategory, Unit> content) {
        Intrinsics.checkNotNullParameter(preferenceScreen, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        if (z) {
            Context context = preferenceScreen.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            HCOUIPreferenceCategory hCOUIPreferenceCategory = new HCOUIPreferenceCategory(context, null);
            preferenceScreen.addPreference(hCOUIPreferenceCategory);
            content.invoke(hCOUIPreferenceCategory);
        }
    }

    default void h1(@NotNull PreferenceGroup preferenceGroup, int i, boolean z, @NotNull Function1<? super ViewGroup, Unit> content) {
        Intrinsics.checkNotNullParameter(preferenceGroup, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        if (z) {
            Context context = preferenceGroup.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            LayoutPreference layoutPreference = new LayoutPreference(context);
            layoutPreference.setLayoutResource(i);
            layoutPreference.r(content);
            preferenceGroup.addPreference(layoutPreference);
        }
    }

    default void l6(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String key, boolean z, @NotNull Function1<? super COUISwitchWithDividerPreference, Unit> content) {
        Intrinsics.checkNotNullParameter(cOUIPreferenceCategory, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(content, "content");
        if (z) {
            COUISwitchWithDividerPreference cOUISwitchWithDividerPreference = new COUISwitchWithDividerPreference(cOUIPreferenceCategory.getContext());
            cOUISwitchWithDividerPreference.setKey(key);
            cOUISwitchWithDividerPreference.setPersistent(false);
            cOUIPreferenceCategory.addPreference(cOUISwitchWithDividerPreference);
            content.invoke(cOUISwitchWithDividerPreference);
        }
    }

    default void m6(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String key, boolean z, @NotNull Function1<? super COUIListPreference, Unit> content) {
        Intrinsics.checkNotNullParameter(cOUIPreferenceCategory, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(content, "content");
        if (z) {
            COUIListPreference cOUIListPreference = new COUIListPreference(cOUIPreferenceCategory.getContext(), null);
            cOUIListPreference.setKey(key);
            cOUIListPreference.setPersistent(false);
            cOUIPreferenceCategory.addPreference(cOUIListPreference);
            content.invoke(cOUIListPreference);
        }
    }

    default void m7(@NotNull Preference preference, @NotNull final Function1<? super Preference, Unit> click) {
        Intrinsics.checkNotNullParameter(preference, "<this>");
        Intrinsics.checkNotNullParameter(click, "click");
        preference.setOnPreferenceClickListener(new Preference.OnPreferenceClickListener() { // from class: com.oplus.aiunit.vision.gte
            @Override // androidx.preference.Preference.OnPreferenceClickListener
            public final boolean onPreferenceClick(Preference preference2) {
                return PrefDsl.B5(click, preference2);
            }
        });
    }

    default void r5(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String key, @NotNull final Calendar defaultCalendar, boolean z, @NotNull final Function1<? super DialogCOUIPreference, Unit> content) {
        Intrinsics.checkNotNullParameter(cOUIPreferenceCategory, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(defaultCalendar, "defaultCalendar");
        Intrinsics.checkNotNullParameter(content, "content");
        if (z) {
            y5(this, cOUIPreferenceCategory, key, false, new Function1() { // from class: com.oplus.aiunit.vision.vte
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return PrefDsl.A9(content, defaultCalendar, (DialogCOUIPreference) obj);
                }
            }, 2, null);
        }
    }

    default void s4(@NotNull Preference preference, @NotNull final Function1<Object, Unit> change) {
        Intrinsics.checkNotNullParameter(preference, "<this>");
        Intrinsics.checkNotNullParameter(change, "change");
        final Ref.LongRef longRef = new Ref.LongRef();
        preference.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.oplus.aiunit.vision.aue
            @Override // androidx.preference.Preference.OnPreferenceChangeListener
            public final boolean onPreferenceChange(Preference preference2, Object obj) {
                return PrefDsl.p8(longRef, change, preference2, obj);
            }
        });
    }

    default void v9(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, boolean z, @NotNull Function1<? super COUIMarkWithDividerPreference, Unit> content) {
        Intrinsics.checkNotNullParameter(cOUIPreferenceCategory, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        if (z) {
            COUIMarkWithDividerPreference cOUIMarkWithDividerPreference = new COUIMarkWithDividerPreference(cOUIPreferenceCategory.getContext());
            cOUIPreferenceCategory.addPreference(cOUIMarkWithDividerPreference);
            content.invoke(cOUIMarkWithDividerPreference);
        }
    }

    default void w1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, boolean z, @NotNull Function1<? super COUIMarkPreference, Unit> content) {
        Intrinsics.checkNotNullParameter(cOUIPreferenceCategory, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        if (z) {
            COUIMarkPreference cOUIMarkPreference = new COUIMarkPreference(cOUIPreferenceCategory.getContext());
            cOUIPreferenceCategory.addPreference(cOUIMarkPreference);
            content.invoke(cOUIMarkPreference);
        }
    }

    default void x1(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, boolean z, @NotNull Function1<? super COUIInputPreference, Unit> content) {
        Intrinsics.checkNotNullParameter(cOUIPreferenceCategory, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        if (z) {
            COUIInputPreference cOUIInputPreference = new COUIInputPreference(cOUIPreferenceCategory.getContext());
            cOUIPreferenceCategory.addPreference(cOUIInputPreference);
            content.invoke(cOUIInputPreference);
        }
    }

    @Nullable
    default LayoutPreference x3(@NotNull PreferenceGroup preferenceGroup, int i, boolean z, boolean z2, @NotNull final Function1<? super LinearLayout, Unit> content) {
        Intrinsics.checkNotNullParameter(preferenceGroup, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        if (!z2) {
            return null;
        }
        Context context = preferenceGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LayoutPreference layoutPreference = new LayoutPreference(context);
        layoutPreference.q(true);
        layoutPreference.u(z);
        layoutPreference.setLayoutResource(i);
        layoutPreference.r(new Function1() { // from class: com.oplus.aiunit.vision.wte
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return PrefDsl.P5(content, (ViewGroup) obj);
            }
        });
        preferenceGroup.addPreference(layoutPreference);
        return layoutPreference;
    }

    default void z0(@NotNull COUIPreferenceCategory cOUIPreferenceCategory, @NotNull String key, boolean z, @NotNull Function1<? super HCOUISwitchLoadingPreference, Unit> content) {
        Intrinsics.checkNotNullParameter(cOUIPreferenceCategory, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(content, "content");
        if (z) {
            Context context = cOUIPreferenceCategory.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            HCOUISwitchLoadingPreference hCOUISwitchLoadingPreference = new HCOUISwitchLoadingPreference(context);
            hCOUISwitchLoadingPreference.setKey(key);
            hCOUISwitchLoadingPreference.setPersistent(false);
            cOUIPreferenceCategory.addPreference(hCOUISwitchLoadingPreference);
            content.invoke(hCOUISwitchLoadingPreference);
        }
    }

    default void z3(@NotNull final COUIMarkWithDividerPreference cOUIMarkWithDividerPreference, @NotNull final Function2<? super Boolean, ? super Continuation<? super Unit>, ? extends Object> action) {
        Intrinsics.checkNotNullParameter(cOUIMarkWithDividerPreference, "<this>");
        Intrinsics.checkNotNullParameter(action, "action");
        cOUIMarkWithDividerPreference.setOnPreferenceChangeListener(new Preference.OnPreferenceChangeListener() { // from class: com.oplus.aiunit.vision.xte
            @Override // androidx.preference.Preference.OnPreferenceChangeListener
            public final boolean onPreferenceChange(Preference preference, Object obj) {
                return PrefDsl.y3(cOUIMarkWithDividerPreference, action, preference, obj);
            }
        });
    }
}
