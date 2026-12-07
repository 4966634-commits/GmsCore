package com.heytap.sports.track.widget;

import android.animation.Animator;
import android.animation.LayoutTransition;
import android.animation.ObjectAnimator;
import android.animation.PropertyValuesHolder;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.text.SpannableString;
import android.text.style.RelativeSizeSpan;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.Group;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.CervicalMucusRecord;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.media3.exoplayer.ExoPlayer;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.picker.COUINumberPicker;
import com.coui.appcompat.preference.COUICheckedLinearLayout;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.google.android.gms.maps.MapView;
import com.google.android.gms.maps.a;
import com.google.android.gms.maps.model.LatLng;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.task.ThreadUtils;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.heytap.sports.R$drawable;
import com.heytap.sports.R$id;
import com.heytap.sports.R$layout;
import com.heytap.sports.track.TrackAniViewModel;
import com.heytap.sports.track.TrackAniViewModelKt;
import com.heytap.sports.track.b;
import com.heytap.sports.track.data.TraceStyle;
import com.heytap.sports.track.widget.TrackAniView;
import com.heytap.sports.track.worker.TrackReplay;
import com.heytap.wearable.support.watchface.common.utils.ResourcesUtil;
import com.oplus.aiunit.vision.DataStyle;
import com.oplus.aiunit.vision.MapStyle;
import com.oplus.aiunit.vision.TrackConfig;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.hon;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.ln1;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.qr;
import com.oplus.aiunit.vision.us2;
import com.oplus.aiunit.vision.vmn;
import com.oplus.aiunit.vision.vs2;
import com.oplus.aiunit.vision.yfd;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CancellationException;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.ranges.IntRange;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Job;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u0094\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\r\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u001c\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0007\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0019\u0010\f\u001a\u00020\u000b2\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u001f\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013JC\u0010\u0018\u001a\u00020\u000b2*\u0010\u0017\u001a&\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u00150\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u00160\u00140\u00142\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u000f\u0010\u001c\u001a\u00020\u000bH\u0002¢\u0006\u0004\b\u001c\u0010\u001bJ7\u0010\"\u001a\u00020\u000b2\u0016\b\u0002\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0016\u0012\u0004\u0012\u00020\u001d\u0018\u00010\u00142\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0002¢\u0006\u0004\b\"\u0010#J\u000f\u0010$\u001a\u00020\u000bH\u0002¢\u0006\u0004\b$\u0010\u001bJ\u000f\u0010%\u001a\u00020\u000bH\u0002¢\u0006\u0004\b%\u0010\u001bJ\u0017\u0010(\u001a\u00020\u000b2\u0006\u0010'\u001a\u00020&H\u0002¢\u0006\u0004\b(\u0010)J\u0017\u0010,\u001a\u00020\u000b2\u0006\u0010+\u001a\u00020*H\u0002¢\u0006\u0004\b,\u0010-J\u0017\u00100\u001a\u00020\u000b2\u0006\u0010/\u001a\u00020.H\u0002¢\u0006\u0004\b0\u00101J\u0013\u00102\u001a\u00020\u0016*\u00020\u000eH\u0002¢\u0006\u0004\b2\u00103J\u000f\u00104\u001a\u00020\u000bH\u0002¢\u0006\u0004\b4\u0010\u001bJ\u000f\u00105\u001a\u00020\u000bH\u0002¢\u0006\u0004\b5\u0010\u001bJ%\u0010;\u001a\u00020\u00002\u0006\u00107\u001a\u0002062\u0006\u00109\u001a\u0002082\u0006\u0010\u001e\u001a\u00020:¢\u0006\u0004\b;\u0010<J\u0015\u0010?\u001a\u00020\u000b2\u0006\u0010>\u001a\u00020=¢\u0006\u0004\b?\u0010@J\u001f\u0010D\u001a\u00020\u000b2\u0006\u0010A\u001a\u00020\u00152\b\u0010C\u001a\u0004\u0018\u00010B¢\u0006\u0004\bD\u0010EJ#\u0010H\u001a\u00020\u000b2\b\u0010G\u001a\u0004\u0018\u00010F2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\bH\u0010IJ\u0013\u0010K\u001a\u00020\u000b*\u00020JH\u0007¢\u0006\u0004\bK\u0010LJ\u0015\u0010O\u001a\u00020\u00162\u0006\u0010N\u001a\u00020M¢\u0006\u0004\bO\u0010PJ\r\u0010Q\u001a\u00020\u000b¢\u0006\u0004\bQ\u0010\u001bJ\r\u0010R\u001a\u00020\u000b¢\u0006\u0004\bR\u0010\u001bJ\r\u0010S\u001a\u00020*¢\u0006\u0004\bS\u0010TJ\r\u0010U\u001a\u00020\u000b¢\u0006\u0004\bU\u0010\u001bJ\r\u0010V\u001a\u00020\u000b¢\u0006\u0004\bV\u0010\u001bJ#\u0010X\u001a\u00020\u000b2\u0014\u0010>\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u0015\u0012\u0004\u0012\u00020\u000b0W¢\u0006\u0004\bX\u0010YJ\r\u0010Z\u001a\u00020\u000b¢\u0006\u0004\bZ\u0010\u001bJ\r\u0010[\u001a\u00020\u000b¢\u0006\u0004\b[\u0010\u001bJ\r\u0010\\\u001a\u00020\u000b¢\u0006\u0004\b\\\u0010\u001bR\u0014\u0010_\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b]\u0010^R\"\u0010f\u001a\u00020:8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b`\u0010a\u001a\u0004\bb\u0010c\"\u0004\bd\u0010eR\"\u0010n\u001a\u00020g8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bh\u0010i\u001a\u0004\bj\u0010k\"\u0004\bl\u0010mR\"\u00109\u001a\u0002088\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bo\u0010p\u001a\u0004\bq\u0010r\"\u0004\bs\u0010tR\"\u00107\u001a\u0002068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bu\u0010v\u001a\u0004\bw\u0010x\"\u0004\by\u0010zR\u0018\u0010>\u001a\u0004\u0018\u00010=8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b{\u0010|R\u001e\u0010\u0082\u0001\u001a\u00020}8@X\u0080\u0084\u0002¢\u0006\u000e\n\u0004\b~\u0010\u007f\u001a\u0006\b\u0080\u0001\u0010\u0081\u0001R \u0010\u0087\u0001\u001a\u00030\u0083\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0084\u0001\u0010\u007f\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001R \u0010\u008c\u0001\u001a\u00030\u0088\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0089\u0001\u0010\u007f\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001R\u001f\u0010\u0090\u0001\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u008d\u0001\u0010\u007f\u001a\u0006\b\u008e\u0001\u0010\u008f\u0001R \u0010\u0093\u0001\u001a\u00030\u0083\u00018FX\u0086\u0084\u0002¢\u0006\u000f\n\u0005\b\u0091\u0001\u0010\u007f\u001a\u0006\b\u0092\u0001\u0010\u0086\u0001R\u001f\u0010\u0096\u0001\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0094\u0001\u0010\u007f\u001a\u0006\b\u0095\u0001\u0010\u008f\u0001R \u0010\u009b\u0001\u001a\u00030\u0097\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u0098\u0001\u0010\u007f\u001a\u0006\b\u0099\u0001\u0010\u009a\u0001R\u001f\u0010\u009e\u0001\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u009c\u0001\u0010\u007f\u001a\u0006\b\u009d\u0001\u0010\u008f\u0001R\u001f\u0010¡\u0001\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b\u009f\u0001\u0010\u007f\u001a\u0006\b \u0001\u0010\u008f\u0001R\u001f\u0010¤\u0001\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b¢\u0001\u0010\u007f\u001a\u0006\b£\u0001\u0010\u008f\u0001R\u001f\u0010§\u0001\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b¥\u0001\u0010\u007f\u001a\u0006\b¦\u0001\u0010\u008f\u0001R\u001f\u0010ª\u0001\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b¨\u0001\u0010\u007f\u001a\u0006\b©\u0001\u0010\u008f\u0001R\u001f\u0010\u00ad\u0001\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b«\u0001\u0010\u007f\u001a\u0006\b¬\u0001\u0010\u008f\u0001R\u001f\u0010°\u0001\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b®\u0001\u0010\u007f\u001a\u0006\b¯\u0001\u0010\u008f\u0001R\u001f\u0010³\u0001\u001a\u00020\u001f8BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b±\u0001\u0010\u007f\u001a\u0006\b²\u0001\u0010\u008f\u0001R \u0010¸\u0001\u001a\u00030´\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\bµ\u0001\u0010\u007f\u001a\u0006\b¶\u0001\u0010·\u0001R \u0010»\u0001\u001a\u00030´\u00018BX\u0082\u0084\u0002¢\u0006\u000f\n\u0005\b¹\u0001\u0010\u007f\u001a\u0006\bº\u0001\u0010·\u0001R\u001c\u0010¿\u0001\u001a\u0005\u0018\u00010¼\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b½\u0001\u0010¾\u0001R!\u0010Ä\u0001\u001a\n\u0012\u0005\u0012\u00030Á\u00010À\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R*\u0010Ê\u0001\u001a\u0004\u0018\u00010\t8\u0000@\u0000X\u0080\u000e¢\u0006\u0017\n\u0006\bÅ\u0001\u0010Æ\u0001\u001a\u0006\bÇ\u0001\u0010È\u0001\"\u0005\bÉ\u0001\u0010\rR\u001b\u0010Í\u0001\u001a\u0005\u0018\u00010Ë\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b^\u0010Ì\u0001R\u0019\u0010Ð\u0001\u001a\u00020*8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÎ\u0001\u0010Ï\u0001R\u001a\u0010\n\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÑ\u0001\u0010Æ\u0001R;\u0010×\u0001\u001a\u001e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0007\u0012\u0005\u0018\u00010Ë\u0001\u0012\u0004\u0012\u00020\u000b0Ò\u00018\u0000X\u0080\u0004¢\u0006\u0010\n\u0006\bÓ\u0001\u0010Ô\u0001\u001a\u0006\bÕ\u0001\u0010Ö\u0001R\u001c\u0010Û\u0001\u001a\u0005\u0018\u00010Ø\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÙ\u0001\u0010Ú\u0001R\u0019\u0010G\u001a\u0004\u0018\u00010F8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b,\u0010Ü\u0001R\u0017\u0010ß\u0001\u001a\u00030Ý\u00018\u0002X\u0083\u0004¢\u0006\u0007\n\u0005\bO\u0010Þ\u0001¨\u0006à\u0001"}, d2 = {"Lcom/heytap/sports/track/widget/TrackAniView;", "Landroid/widget/FrameLayout;", "Lcom/heytap/sporthealth/blib/helper/ViewDsl;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/heytap/sports/track/worker/TrackReplay;", "externalReplay", "", "e0", "(Lcom/heytap/sports/track/worker/TrackReplay;)V", "", "progress", "", "index", "Z0", "(FI)V", "Lkotlin/Pair;", "Landroid/graphics/Bitmap;", "", "scoreUiData", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "(Lkotlin/Pair;I)V", "X0", "()V", "n0", "", "data", "Landroid/widget/TextView;", DBHealthReviewPlan.TITLE, DBHealthReviewPlan.DESC, "U0", "(Lkotlin/Pair;Landroid/widget/TextView;Landroid/widget/TextView;)V", "o0", "p0", "Lcom/heytap/sports/track/data/TraceStyle;", "style", "V0", "(Lcom/heytap/sports/track/data/TraceStyle;)V", "", CervicalMucusRecord.Sensation.LIGHT, ExifInterface.LONGITUDE_WEST, "(Z)V", "Lcom/oplus/aiunit/vision/y8b;", "mapStyle", "k0", "(Lcom/oplus/aiunit/vision/y8b;)V", "O0", "(F)Ljava/lang/String;", "m0", "P0", "Lcom/heytap/sports/track/TrackAniViewModel;", "viewModel", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "Lcom/oplus/aiunit/vision/vmn;", "a0", "(Lcom/heytap/sports/track/TrackAniViewModel;Landroidx/appcompat/app/AppCompatActivity;Lcom/oplus/aiunit/vision/vmn;)Lcom/heytap/sports/track/widget/TrackAniView;", "Lcom/oplus/aiunit/vision/hon;", "callback", "setCallback", "(Lcom/oplus/aiunit/vision/hon;)V", "cover", "Landroid/graphics/drawable/Drawable;", ResourcesUtil.ResourceType.DRAWABLE, "M0", "(Landroid/graphics/Bitmap;Landroid/graphics/drawable/Drawable;)V", "Landroid/os/Bundle;", "savedInstanceState", "u0", "(Landroid/os/Bundle;Lcom/heytap/sports/track/worker/TrackReplay;)V", "Landroid/view/ViewGroup;", "c1", "(Landroid/view/ViewGroup;)V", "", "durationInMillis", "d0", "(J)Ljava/lang/String;", "D0", "y0", "i0", "()Z", "c0", "X", "Lkotlin/Function1;", "S0", "(Lkotlin/jvm/functions/Function1;)V", "K0", "J0", "H0", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "I", "dp36", "j", "Lcom/oplus/aiunit/vision/vmn;", "getTrackData", "()Lcom/oplus/aiunit/vision/vmn;", "setTrackData", "(Lcom/oplus/aiunit/vision/vmn;)V", "trackData", "Landroidx/lifecycle/LifecycleCoroutineScope;", "k", "Landroidx/lifecycle/LifecycleCoroutineScope;", "getLifecycleScope", "()Landroidx/lifecycle/LifecycleCoroutineScope;", "setLifecycleScope", "(Landroidx/lifecycle/LifecycleCoroutineScope;)V", "lifecycleScope", CmcdData.STREAM_TYPE_LIVE, "Landroidx/appcompat/app/AppCompatActivity;", "getActivity", "()Landroidx/appcompat/app/AppCompatActivity;", "setActivity", "(Landroidx/appcompat/app/AppCompatActivity;)V", CmcdData.OBJECT_TYPE_MANIFEST, "Lcom/heytap/sports/track/TrackAniViewModel;", "getViewModel", "()Lcom/heytap/sports/track/TrackAniViewModel;", "setViewModel", "(Lcom/heytap/sports/track/TrackAniViewModel;)V", "n", "Lcom/oplus/aiunit/vision/hon;", "Lcom/google/android/gms/maps/MapView;", "o", "Lkotlin/Lazy;", "getMap$sport_impl_release", "()Lcom/google/android/gms/maps/MapView;", "map", "Landroid/widget/ImageView;", TtmlNode.TAG_P, "getMapCover", "()Landroid/widget/ImageView;", "mapCover", "Landroid/view/View;", "q", "getBackArrow", "()Landroid/view/View;", "backArrow", "r", "getUserInfoName", "()Landroid/widget/TextView;", "userInfoName", CmcdData.STREAMING_FORMAT_SS, "getUserInfoAvatar", "userInfoAvatar", "t", "getUserInfoTime", "userInfoTime", "Landroidx/constraintlayout/widget/Group;", "u", "getSampleGroup", "()Landroidx/constraintlayout/widget/Group;", "sampleGroup", "v", "getTvDistance", "tvDistance", "w", "getTvTime", "tvTime", "x", "getTvTimeTitle", "tvTimeTitle", "y", "getTvPace", "tvPace", "z", "getTvPaceTitle", "tvPaceTitle", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "getTvCailor", "tvCailor", "B", "getTvCailorTitle", "tvCailorTitle", "C", "getTvTimeing", "tvTimeing", "Landroid/widget/LinearLayout;", "D", "getBestResult", "()Landroid/widget/LinearLayout;", "bestResult", ExifInterface.LONGITUDE_EAST, "getCurveContainer", "curveContainer", "Lcom/google/android/gms/maps/a;", UserInfo.SEX_FEMALE, "Lcom/google/android/gms/maps/a;", "googleMap", "", "Lcom/google/android/gms/maps/model/LatLng;", "G", "Ljava/util/List;", "tracks", "H", "Lcom/heytap/sports/track/worker/TrackReplay;", "getTrackReplay$sport_impl_release", "()Lcom/heytap/sports/track/worker/TrackReplay;", "setTrackReplay$sport_impl_release", "trackReplay", "Landroid/animation/Animator;", "Landroid/animation/Animator;", "animator", "L", "Z", "showTimeing", "M", "Lkotlin/Function3;", "Q", "Lkotlin/jvm/functions/Function3;", "getTrackAnimationListener$sport_impl_release", "()Lkotlin/jvm/functions/Function3;", "trackAnimationListener", "Lkotlinx/coroutines/Job;", "R", "Lkotlinx/coroutines/Job;", "aniJob", "Landroid/os/Bundle;", "Lcom/oplus/aiunit/vision/yfd;", "Lcom/oplus/aiunit/vision/yfd;", "onMapLoadedListener", "sport_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTrackAniView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TrackAniView.kt\ncom/heytap/sports/track/widget/TrackAniView\n+ 2 View.kt\nandroidx/core/view/ViewKt\n+ 3 ViewGroup.kt\nandroidx/core/view/ViewGroupKt\n+ 4 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,492:1\n256#2,2:493\n254#2:503\n256#2,2:504\n53#3,2:495\n56#3:498\n53#3,2:499\n56#3:502\n53#3,2:506\n56#3:509\n200#4:497\n200#4:501\n200#4:508\n1869#5,2:510\n*S KotlinDebug\n*F\n+ 1 TrackAniView.kt\ncom/heytap/sports/track/widget/TrackAniView\n*L\n147#1:493,2\n453#1:503\n454#1:504,2\n418#1:495,2\n418#1:498\n424#1:499,2\n424#1:502\n224#1:506,2\n224#1:509\n419#1:497\n425#1:501\n225#1:508\n236#1:510,2\n*E\n"})
/* loaded from: classes7.dex */
public final class TrackAniView extends FrameLayout implements ViewDsl {

    /* renamed from: A, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvCailor;

    /* renamed from: B, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvCailorTitle;

    /* renamed from: C, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvTimeing;

    /* renamed from: D, reason: from kotlin metadata */
    @NotNull
    public final Lazy bestResult;

    /* renamed from: E, reason: from kotlin metadata */
    @NotNull
    public final Lazy curveContainer;

    /* renamed from: F, reason: from kotlin metadata */
    @Nullable
    public a googleMap;

    /* renamed from: G, reason: from kotlin metadata */
    @NotNull
    public List<LatLng> tracks;

    /* renamed from: H, reason: from kotlin metadata */
    @Nullable
    public TrackReplay trackReplay;

    /* renamed from: I, reason: from kotlin metadata */
    @Nullable
    public Animator animator;

    /* renamed from: L, reason: from kotlin metadata */
    public boolean showTimeing;

    /* renamed from: M, reason: from kotlin metadata */
    @Nullable
    public TrackReplay externalReplay;

    /* renamed from: Q, reason: from kotlin metadata */
    @NotNull
    public final Function3<Float, Integer, Animator, Unit> trackAnimationListener;

    /* renamed from: R, reason: from kotlin metadata */
    @Nullable
    public Job aniJob;

    /* renamed from: W, reason: from kotlin metadata */
    @Nullable
    public Bundle savedInstanceState;

    /* renamed from: d0, reason: from kotlin metadata */
    @SuppressLint({"MissingPermission"})
    @NotNull
    public final yfd onMapLoadedListener;

    /* renamed from: i, reason: from kotlin metadata */
    public final int dp36;

    /* renamed from: j, reason: from kotlin metadata */
    public vmn trackData;

    /* renamed from: k, reason: from kotlin metadata */
    public LifecycleCoroutineScope lifecycleScope;

    /* renamed from: l, reason: from kotlin metadata */
    public AppCompatActivity activity;

    /* renamed from: m, reason: from kotlin metadata */
    public TrackAniViewModel viewModel;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public hon callback;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public final Lazy map;

    /* renamed from: p, reason: from kotlin metadata */
    @NotNull
    public final Lazy mapCover;

    /* renamed from: q, reason: from kotlin metadata */
    @NotNull
    public final Lazy backArrow;

    /* renamed from: r, reason: from kotlin metadata */
    @NotNull
    public final Lazy userInfoName;

    /* renamed from: s, reason: from kotlin metadata */
    @NotNull
    public final Lazy userInfoAvatar;

    /* renamed from: t, reason: from kotlin metadata */
    @NotNull
    public final Lazy userInfoTime;

    /* renamed from: u, reason: from kotlin metadata */
    @NotNull
    public final Lazy sampleGroup;

    /* renamed from: v, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvDistance;

    /* renamed from: w, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvTime;

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvTimeTitle;

    /* renamed from: y, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvPace;

    /* renamed from: z, reason: from kotlin metadata */
    @NotNull
    public final Lazy tvPaceTitle;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    @JvmOverloads
    public TrackAniView(@NotNull Context context) {
        this(context, null, 2, 0 == true ? 1 : 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    public static final void A0(final TrackAniView trackAniView) {
        trackAniView.getActivity().runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.nnn
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                TrackAniView.B0(this.i);
            }
        });
    }

    public static final void B0(TrackAniView trackAniView) throws Throwable {
        trackAniView.y0();
    }

    public static final void F0(final TrackAniView trackAniView) {
        trackAniView.getActivity().runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.lnn
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                TrackAniView.G0(this.i);
            }
        });
    }

    public static final void G0(TrackAniView trackAniView) throws Throwable {
        trackAniView.D0();
    }

    public static final void I0(TrackAniView trackAniView, a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        BuildersKt__Builders_commonKt.launch$default(trackAniView.getLifecycleScope(), null, null, new TrackAniView$onMapLoadedListener$1$1(trackAniView, it, null), 3, null);
    }

    public static final Group L0(TrackAniView trackAniView) {
        return (Group) trackAniView.findViewById(R$id.sample_group);
    }

    public static final void Q0(final TrackAniView trackAniView) {
        trackAniView.getActivity().runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.mnn
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                TrackAniView.R0(this.i);
            }
        });
    }

    public static final void R0(TrackAniView trackAniView) throws Throwable {
        trackAniView.P0();
    }

    public static final void T0(Function1 function1, Bitmap bitmap) {
        f2b.c("track_ani", "snapshotMap result bitmap=" + bitmap);
        function1.invoke(bitmap);
    }

    public static final void W0(TrackAniView trackAniView, TrackReplay trackReplay) {
        BuildersKt__Builders_commonKt.launch$default(trackAniView.getLifecycleScope(), null, null, new TrackAniView$traceStyleChange$1$1$1(trackReplay, null), 3, null);
    }

    public static final View Y(TrackAniView trackAniView) {
        return trackAniView.findViewById(R$id.trace_back_arrow);
    }

    public static final void Y0(TrackAniView trackAniView) {
        hon honVar = trackAniView.callback;
        if (honVar != null) {
            honVar.t8();
        }
    }

    public static final LinearLayout Z(TrackAniView trackAniView) {
        return (LinearLayout) trackAniView.findViewById(R$id.best_result);
    }

    public static final void a1(TrackAniView trackAniView, float f, int i, List list) {
        LinearLayout curveContainer = trackAniView.getCurveContainer();
        int childCount = curveContainer.getChildCount();
        for (int i2 = 0; i2 < childCount; i2++) {
            View childAt = curveContainer.getChildAt(i2);
            if (!(childAt instanceof TrackCurveLayout)) {
                childAt = null;
            }
            TrackCurveLayout trackCurveLayout = (TrackCurveLayout) childAt;
            if (trackCurveLayout != null) {
                trackCurveLayout.setProgress(f);
            }
        }
        trackAniView.getTvDistance().setText(trackAniView.O0(trackAniView.getTrackData().getDistance() * f));
        if (trackAniView.showTimeing) {
            trackAniView.getTvTimeing().setText(trackAniView.d0((long) ((trackAniView.getTrackData().getDuration() * i) / (trackAniView.tracks.size() - 1.0d))));
        }
        hon honVar = trackAniView.callback;
        if (honVar != null) {
            honVar.R7(f);
        }
        List list2 = list;
        if (list2 == null || list2.isEmpty()) {
            return;
        }
        f2b.o("track_ani", "=======================" + list + "===========");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            trackAniView.V((Pair) it.next(), i);
        }
    }

    public static final LinearLayout b0(TrackAniView trackAniView) {
        return (LinearLayout) trackAniView.findViewById(R$id.curve_container);
    }

    public static final Unit b1(TrackAniView trackAniView, float f, int i, Animator animator) {
        trackAniView.animator = animator;
        if (animator == null) {
            trackAniView.X0();
        } else {
            Job job = trackAniView.aniJob;
            if (job != null && job.isActive()) {
                trackAniView.Z0(f, i);
            }
        }
        return Unit.INSTANCE;
    }

    public static final TextView e1(TrackAniView trackAniView) {
        return (TextView) trackAniView.findViewById(R$id.tv_cailor_title);
    }

    public static final void f0(final TrackAniView trackAniView, TrackReplay trackReplay, a aVar) {
        TrackReplay trackReplayA;
        if (trackReplay == null || !trackReplay.getInited()) {
            TrackReplay.Companion companion = TrackReplay.INSTANCE;
            List<LatLng> list = trackAniView.tracks;
            List<Boolean> listN = trackAniView.getTrackData().n();
            Bitmap bitmapH = ln1.h(R$drawable.ic_line_running, trackAniView.dp36);
            Intrinsics.checkNotNullExpressionValue(bitmapH, "vector2Bitmap(...)");
            trackReplayA = companion.a(list, listN, new TrackConfig(null, bitmapH, null, 5, null), trackAniView.getTrackData().getDistance(), aVar, trackAniView.trackAnimationListener);
        } else {
            f2b.o("track_diy", "initTrack reuse externalReplay via copyWith");
            trackReplayA = trackReplay.D(aVar, trackAniView.trackAnimationListener);
        }
        trackAniView.trackReplay = trackReplayA;
        f2b.c("track_diy", "origin data > " + trackAniView.getTrackData());
        ThreadUtils.doInBackground("track_ani", new Runnable() { // from class: com.oplus.aiunit.vision.tnn
            @Override // java.lang.Runnable
            public final void run() {
                TrackAniView.g0(this.i);
            }
        }, 400L);
        ThreadUtils.doInUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.unn
            @Override // java.lang.Runnable
            public final void run() throws Throwable {
                TrackAniView.h0(this.i);
            }
        });
    }

    public static final TextView f1(TrackAniView trackAniView) {
        return (TextView) trackAniView.findViewById(R$id.tv_cailor);
    }

    public static final void g0(TrackAniView trackAniView) {
        hon honVar = trackAniView.callback;
        if (honVar != null) {
            honVar.x0(trackAniView.getMap$sport_impl_release());
        }
    }

    private final View getBackArrow() {
        Object value = this.backArrow.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final LinearLayout getBestResult() {
        Object value = this.bestResult.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinearLayout getCurveContainer() {
        Object value = this.curveContainer.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    private final ImageView getMapCover() {
        Object value = this.mapCover.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Group getSampleGroup() {
        Object value = this.sampleGroup.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Group) value;
    }

    private final TextView getTvCailor() {
        Object value = this.tvCailor.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getTvCailorTitle() {
        Object value = this.tvCailorTitle.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getTvDistance() {
        Object value = this.tvDistance.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getTvPace() {
        Object value = this.tvPace.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getTvPaceTitle() {
        Object value = this.tvPaceTitle.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getTvTime() {
        Object value = this.tvTime.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getTvTimeTitle() {
        Object value = this.tvTimeTitle.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getTvTimeing() {
        Object value = this.tvTimeing.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getUserInfoName() {
        Object value = this.userInfoName.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final TextView getUserInfoTime() {
        Object value = this.userInfoTime.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    public static final void h0(TrackAniView trackAniView) throws Throwable {
        trackAniView.P0();
        trackAniView.p0();
    }

    public static final TextView i1(TrackAniView trackAniView) {
        return (TextView) trackAniView.findViewById(R$id.tv_distance);
    }

    public static final ImageView j0(TrackAniView trackAniView) {
        return (ImageView) trackAniView.findViewById(R$id.map_cover);
    }

    public static final TextView j1(TrackAniView trackAniView) {
        return (TextView) trackAniView.findViewById(R$id.tv_pace_title);
    }

    public static final TextView k1(TrackAniView trackAniView) {
        return (TextView) trackAniView.findViewById(R$id.tv_pace);
    }

    public static final MapView l0(TrackAniView trackAniView) {
        return (MapView) trackAniView.findViewById(R$id.map);
    }

    private final void n0() {
        getTvDistance().setText(O0(getTrackData().getDistance()));
        getSampleGroup().setVisibility(0);
        getCurveContainer().setVisibility(8);
        getTvTimeing().setVisibility(8);
        getBestResult().removeAllViews();
    }

    public static final TextView n1(TrackAniView trackAniView) {
        return (TextView) trackAniView.findViewById(R$id.tv_time_title);
    }

    public static final TextView o1(TrackAniView trackAniView) {
        return (TextView) trackAniView.findViewById(R$id.tv_time);
    }

    private final void p0() {
        TrackAniViewModelKt.b(getViewModel().l0(), getActivity(), new Function1() { // from class: com.oplus.aiunit.vision.vnn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TrackAniView.q0((b.Change) obj);
            }
        }, new TrackAniView$observeState$2(this, null));
        TrackAniViewModelKt.b(getViewModel().l0(), getActivity(), new Function1() { // from class: com.oplus.aiunit.vision.wnn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return Boolean.valueOf(TrackAniView.r0((b.Change) obj));
            }
        }, new TrackAniView$observeState$4(this, null));
        TrackAniViewModelKt.b(getViewModel().l0(), getActivity(), new Function1() { // from class: com.oplus.aiunit.vision.xnn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TrackAniView.s0((b.Change) obj);
            }
        }, new TrackAniView$observeState$6(this, null));
        TrackAniViewModelKt.b(getViewModel().l0(), getActivity(), new Function1() { // from class: com.oplus.aiunit.vision.ynn
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TrackAniView.t0((b.Change) obj);
            }
        }, new TrackAniView$observeState$8(this, null));
    }

    public static final MapStyle q0(b.Change it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getConfig().getMapStyle();
    }

    public static final TextView q1(TrackAniView trackAniView) {
        return (TextView) trackAniView.findViewById(R$id.tv_timeing);
    }

    public static final boolean r0(b.Change it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getConfig().getMapStyle().getLight();
    }

    public static final ImageView r1(TrackAniView trackAniView) {
        return (ImageView) trackAniView.findViewById(R$id.user_info_avatar);
    }

    public static final TraceStyle s0(b.Change it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getConfig().getTraceStyle();
    }

    public static final TextView s1(TrackAniView trackAniView) {
        return (TextView) trackAniView.findViewById(R$id.user_info_name);
    }

    public static final DataStyle t0(b.Change it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return it.getConfig().getDataStyle();
    }

    public static final TextView t1(TrackAniView trackAniView) {
        return (TextView) trackAniView.findViewById(R$id.user_info_time);
    }

    public static /* synthetic */ void w0(TrackAniView trackAniView, Bundle bundle, TrackReplay trackReplay, int i, Object obj) {
        if ((i & 2) != 0) {
            trackReplay = null;
        }
        trackAniView.u0(bundle, trackReplay);
    }

    public static final void x0(TrackAniView trackAniView, View view) {
        trackAniView.getActivity().finish();
    }

    public final void D0() throws Throwable {
        TrackReplay trackReplay = this.trackReplay;
        if (trackReplay != null) {
            if (!trackReplay.getInited()) {
                trackReplay.X(new qr() { // from class: com.oplus.aiunit.vision.inn
                    @Override // com.oplus.aiunit.vision.qr
                    public final void run() {
                        TrackAniView.F0(this.a);
                    }
                });
                return;
            }
            getUserInfoAvatar().animate().alpha(1.0f).start();
            getBackArrow().animate().alpha(1.0f).start();
            getUserInfoName().animate().alpha(1.0f).start();
            getUserInfoTime().animate().alpha(1.0f).start();
            a aVar = this.googleMap;
            if (aVar != null) {
                aVar.d(trackReplay.N());
            }
        }
    }

    public final void H0() {
        a aVar = this.googleMap;
        if (aVar != null) {
            aVar.g();
        }
        getMap$sport_impl_release().clearAnimation();
        getMap$sport_impl_release().clearFocus();
        getMap$sport_impl_release().clearDisappearingChildren();
        getMap$sport_impl_release().removeAllViewsInLayout();
        getMap$sport_impl_release().removeAllViews();
        getMap$sport_impl_release().c();
    }

    public final void J0() {
        getMap$sport_impl_release().d();
    }

    public final void K0() {
        getMap$sport_impl_release().e();
    }

    public final void M0(@NotNull Bitmap cover, @Nullable Drawable drawable) {
        Intrinsics.checkNotNullParameter(cover, "cover");
        getMapCover().setImageBitmap(cover);
        getMapCover().setVisibility(0);
        if (drawable != null) {
            getUserInfoAvatar().setImageDrawable(drawable);
        }
    }

    public final String O0(float f) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%.2f", Arrays.copyOf(new Object[]{Float.valueOf(((int) (f / 10)) / 100.0f)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void P0() throws Throwable {
        LinearLayout curveContainer = getCurveContainer();
        int childCount = curveContainer.getChildCount();
        int i = 0;
        while (true) {
            if (i >= childCount) {
                break;
            }
            View childAt = curveContainer.getChildAt(i);
            TrackCurveLayout trackCurveLayout = (TrackCurveLayout) (childAt instanceof TrackCurveLayout ? childAt : null);
            if (trackCurveLayout != null) {
                trackCurveLayout.setProgress(0.0f);
            }
            i++;
        }
        if (this.showTimeing) {
            getTvTimeing().setText("00:00:00");
        }
        getTvDistance().setText(O0(getTrackData().getDistance()));
        TrackReplay trackReplay = this.trackReplay;
        if (trackReplay != null && trackReplay.getInited()) {
            getLifecycleScope().launchWhenCreated(new TrackAniView$showSample$2(this, null));
            return;
        }
        TrackReplay trackReplay2 = this.trackReplay;
        if (trackReplay2 != null) {
            trackReplay2.X(new qr() { // from class: com.oplus.aiunit.vision.jnn
                @Override // com.oplus.aiunit.vision.qr
                public final void run() {
                    TrackAniView.Q0(this.a);
                }
            });
        }
    }

    public final void S0(@NotNull final Function1<? super Bitmap, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        a aVar = this.googleMap;
        if (aVar != null) {
            aVar.t(new a.z() { // from class: com.oplus.aiunit.vision.znn
                @Override // com.google.android.gms.maps.a.z
                public final void a(Bitmap bitmap) {
                    TrackAniView.T0(callback, bitmap);
                }
            });
        } else {
            f2b.v("track_ani", "snapshotMap skipped, googleMap is null");
            callback.invoke(null);
        }
    }

    public final void U0(Pair<String, ? extends CharSequence> data, TextView title, TextView desc) {
        if (data != null) {
            title.setText(data.getFirst());
            desc.setText(data.getSecond());
        } else {
            title.setText("");
            desc.setText("");
        }
    }

    public final void V(Pair<Pair<Bitmap, Bitmap>, Pair<String, String>> scoreUiData, int index) {
        f2b.c("track_ani", "addScoreUI >>> " + scoreUiData + " ");
        TrackReplay trackReplay = this.trackReplay;
        if (trackReplay != null) {
            trackReplay.a0(scoreUiData.getFirst().getFirst(), index);
        }
        View viewInflate = LayoutInflater.from(getContext()).inflate(R$layout.track_best_score_item, (ViewGroup) getBestResult(), false);
        ((ImageView) viewInflate.findViewById(R$id.icon)).setImageBitmap(scoreUiData.getFirst().getSecond());
        ((TextView) viewInflate.findViewById(R$id.title)).setText(scoreUiData.getSecond().getFirst());
        SpannableString spannableString = new SpannableString(scoreUiData.getSecond().getSecond());
        MatchResult matchResultFind$default = Regex.find$default(new Regex("[^0-9|'|.|\"]+"), scoreUiData.getSecond().getSecond(), 0, 2, null);
        IntRange range = matchResultFind$default != null ? matchResultFind$default.getRange() : null;
        if (range != null) {
            spannableString.setSpan(new RelativeSizeSpan(0.5555556f), range.getFirst(), range.getLast() + 1, 33);
        }
        ((TextView) viewInflate.findViewById(R$id.detail)).setText(spannableString);
        getBestResult().addView(viewInflate);
    }

    public final void V0(TraceStyle style) throws Throwable {
        final TrackReplay trackReplay = this.trackReplay;
        if (trackReplay != null) {
            trackReplay.getCom.heytap.databaseengineservice.db.table.DBTableConstants.BreathRateTable.CONFIG java.lang.String().d(style);
            trackReplay.X(new qr() { // from class: com.oplus.aiunit.vision.pnn
                @Override // com.oplus.aiunit.vision.qr
                public final void run() {
                    TrackAniView.W0(this.a, trackReplay);
                }
            });
        }
    }

    public final void W(boolean light) {
        TrackReplay trackReplay = this.trackReplay;
        if (trackReplay != null) {
            TrackConfig trackConfig = trackReplay.getCom.heytap.databaseengineservice.db.table.DBTableConstants.BreathRateTable.CONFIG java.lang.String();
            Bitmap bitmapH = ln1.h(light ? R$drawable.ic_line_running_dark : R$drawable.ic_line_running, this.dp36);
            Intrinsics.checkNotNull(bitmapH);
            trackConfig.c(bitmapH);
        }
    }

    public final void X() {
        if (getMapCover().getVisibility() == 0) {
            getMapCover().setVisibility(8);
        }
        hon honVar = this.callback;
        if (honVar != null) {
            honVar.onAnimationStart();
        }
        this.aniJob = getLifecycleScope().launchWhenCreated(new TrackAniView$aniStart$1(this, null));
    }

    public final void X0() {
        n0();
        postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.rnn
            @Override // java.lang.Runnable
            public final void run() {
                TrackAniView.Y0(this.i);
            }
        }, 500L);
    }

    public final void Z0(final float progress, final int index) {
        final List<Pair<Pair<Bitmap, Bitmap>, Pair<String, String>>> listU = getViewModel().U(progress);
        getActivity().runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.qnn
            @Override // java.lang.Runnable
            public final void run() {
                TrackAniView.a1(this.i, progress, index, listU);
            }
        });
    }

    @NotNull
    public final TrackAniView a0(@NotNull TrackAniViewModel viewModel, @NotNull AppCompatActivity activity, @NotNull vmn data) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(data, "data");
        setViewModel(viewModel);
        setLifecycleScope(LifecycleOwnerKt.getLifecycleScope(activity));
        setActivity(activity);
        setTrackData(data);
        return this;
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
    public <T extends ViewGroup> void button(@NotNull T t, @NotNull Function1<? super COUIButton, Unit> function1) {
        super.button(t, function1);
    }

    public final void c0() throws Throwable {
        Job job = this.aniJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        P0();
        n0();
    }

    @SuppressLint({"ObjectAnimatorBinding"})
    public final void c1(@NotNull ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        LayoutTransition layoutTransition = new LayoutTransition();
        PropertyValuesHolder propertyValuesHolderOfFloat = PropertyValuesHolder.ofFloat("alpha", 0.0f, 1.0f);
        PropertyValuesHolder propertyValuesHolderOfFloat2 = PropertyValuesHolder.ofFloat("scaleX", 0.0f, 1.0f);
        ObjectAnimator objectAnimatorOfPropertyValuesHolder = ObjectAnimator.ofPropertyValuesHolder(new Object(), propertyValuesHolderOfFloat, PropertyValuesHolder.ofFloat("scaleY", 0.0f, 1.0f), propertyValuesHolderOfFloat2);
        Intrinsics.checkNotNullExpressionValue(objectAnimatorOfPropertyValuesHolder, "ofPropertyValuesHolder(...)");
        objectAnimatorOfPropertyValuesHolder.setTarget(null);
        objectAnimatorOfPropertyValuesHolder.setDuration(ExoPlayer.DEFAULT_DETACH_SURFACE_TIMEOUT_MS);
        layoutTransition.setAnimator(2, objectAnimatorOfPropertyValuesHolder);
        viewGroup.setLayoutTransition(layoutTransition);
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

    @NotNull
    public final String d0(long durationInMillis) {
        long j = 3600000;
        long j2 = 60000;
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        String str = String.format("%02d:%02d:%02d", Arrays.copyOf(new Object[]{Long.valueOf(durationInMillis / j), Long.valueOf((durationInMillis % j) / j2), Long.valueOf((durationInMillis % j2) / 1000)}, 3));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final void e0(final TrackReplay externalReplay) {
        List<LatLng> listG = getTrackData().g();
        if (listG == null) {
            listG = CollectionsKt.emptyList();
        }
        this.tracks = listG;
        final a aVar = this.googleMap;
        if (aVar != null) {
            ThreadUtils.doInBackground("ani_track", new Runnable() { // from class: com.oplus.aiunit.vision.gnn
                @Override // java.lang.Runnable
                public final void run() {
                    TrackAniView.f0(this.i, externalReplay, aVar);
                }
            });
        }
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public FrameLayout.LayoutParams frameLayoutParam(@NotNull View view, int i, int i2, @NotNull Function1<? super FrameLayout.LayoutParams, Unit> function1) {
        return super.frameLayoutParam(view, i, i2, function1);
    }

    @NotNull
    public final AppCompatActivity getActivity() {
        AppCompatActivity appCompatActivity = this.activity;
        if (appCompatActivity != null) {
            return appCompatActivity;
        }
        Intrinsics.throwUninitializedPropertyAccessException("activity");
        return null;
    }

    @NotNull
    public final LifecycleCoroutineScope getLifecycleScope() {
        LifecycleCoroutineScope lifecycleCoroutineScope = this.lifecycleScope;
        if (lifecycleCoroutineScope != null) {
            return lifecycleCoroutineScope;
        }
        Intrinsics.throwUninitializedPropertyAccessException("lifecycleScope");
        return null;
    }

    @NotNull
    public final MapView getMap$sport_impl_release() {
        Object value = this.map.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (MapView) value;
    }

    @NotNull
    public final Function3<Float, Integer, Animator, Unit> getTrackAnimationListener$sport_impl_release() {
        return this.trackAnimationListener;
    }

    @NotNull
    public final vmn getTrackData() {
        vmn vmnVar = this.trackData;
        if (vmnVar != null) {
            return vmnVar;
        }
        Intrinsics.throwUninitializedPropertyAccessException("trackData");
        return null;
    }

    @Nullable
    /* renamed from: getTrackReplay$sport_impl_release, reason: from getter */
    public final TrackReplay getTrackReplay() {
        return this.trackReplay;
    }

    @NotNull
    public final ImageView getUserInfoAvatar() {
        Object value = this.userInfoAvatar.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ImageView) value;
    }

    @NotNull
    public final TrackAniViewModel getViewModel() {
        TrackAniViewModel trackAniViewModel = this.viewModel;
        if (trackAniViewModel != null) {
            return trackAniViewModel;
        }
        Intrinsics.throwUninitializedPropertyAccessException("viewModel");
        return null;
    }

    public final boolean i0() {
        Job job = this.aniJob;
        return job != null && job.isActive();
    }

    public final void k0(MapStyle mapStyle) {
        a aVar = this.googleMap;
        if (aVar != null) {
            aVar.p(mapStyle.getMapType());
        }
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public LinearLayout.LayoutParams linearParam(@NotNull View view, int i, int i2, @NotNull Function1<? super LinearLayout.LayoutParams, Unit> function1) {
        return super.linearParam(view, i, i2, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void linearlayout(@NotNull T t, int i, int i2, float f, @NotNull Function1<? super LinearLayout, Unit> function1) {
        super.linearlayout(t, i, i2, f, function1);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void loading(@NotNull T t, int i, @NotNull Function1<? super COUICompProgressIndicator, Unit> function1) {
        super.loading(t, i, function1);
    }

    public final void m0() {
        getViewModel().M();
        getCurveContainer().setVisibility(0);
        if (this.showTimeing) {
            getTvTimeing().setText("00:00:00");
            getTvTimeing().setVisibility(0);
        }
        LinearLayout curveContainer = getCurveContainer();
        int childCount = curveContainer.getChildCount();
        for (int i = 0; i < childCount; i++) {
            View childAt = curveContainer.getChildAt(i);
            if (!(childAt instanceof TrackCurveLayout)) {
                childAt = null;
            }
            TrackCurveLayout trackCurveLayout = (TrackCurveLayout) childAt;
            if (trackCurveLayout != null) {
                trackCurveLayout.setProgress(0.0f);
            }
        }
    }

    public final void o0() {
        vmn trackData = getTrackData();
        U0(trackData.h(), getTvTimeTitle(), getTvTime());
        U0(trackData.i(), getTvPaceTitle(), getTvPace());
        U0(trackData.k(), getTvCailorTitle(), getTvCailor());
        getTvDistance().setText(O0(trackData.getDistance()));
        getUserInfoName().setText(trackData.getUserName());
        getUserInfoTime().setText(trackData.getTime());
        com.bumptech.glide.a.t(getContext()).x(trackData.getCom.heytap.databaseengineservice.db.table.DBTableConstants.DBFamilyMemberInfoTable.AVATAR java.lang.String()).I0(getUserInfoAvatar());
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void pading(@NotNull T t, int i, int i2) {
        super.pading(t, i, i2);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void preferenceSummaryStyle(@NotNull TextView textView, @Nullable Float f) {
        super.preferenceSummaryStyle(textView, f);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public void preferenceTitleStyle(@NotNull TextView textView, @Nullable Float f) {
        super.preferenceTitleStyle(textView, f);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends ViewGroup> void row(@NotNull T t, int i, int i2, @NotNull Function1<? super COUICheckedLinearLayout, Unit> function1) {
        super.row(t, i, i2, function1);
    }

    public final void setActivity(@NotNull AppCompatActivity appCompatActivity) {
        Intrinsics.checkNotNullParameter(appCompatActivity, "<set-?>");
        this.activity = appCompatActivity;
    }

    public final void setCallback(@NotNull hon callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.callback = callback;
    }

    public final void setLifecycleScope(@NotNull LifecycleCoroutineScope lifecycleCoroutineScope) {
        Intrinsics.checkNotNullParameter(lifecycleCoroutineScope, "<set-?>");
        this.lifecycleScope = lifecycleCoroutineScope;
    }

    public final void setTrackData(@NotNull vmn vmnVar) {
        Intrinsics.checkNotNullParameter(vmnVar, "<set-?>");
        this.trackData = vmnVar;
    }

    public final void setTrackReplay$sport_impl_release(@Nullable TrackReplay trackReplay) {
        this.trackReplay = trackReplay;
    }

    public final void setViewModel(@NotNull TrackAniViewModel trackAniViewModel) {
        Intrinsics.checkNotNullParameter(trackAniViewModel, "<set-?>");
        this.viewModel = trackAniViewModel;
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
    public int themeBgColor(@NotNull Context context) {
        return super.themeBgColor(context);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    @NotNull
    public Function1<COUIAlertDialogBuilder, Unit> timeLimitPickerCreater(@NotNull Function0<Pair<Integer, Integer>> function0, int i, @Nullable Function0<Pair<Integer, Integer>> function02, @Nullable Function0<Pair<Integer, Integer>> function03, @NotNull CharSequence charSequence, @NotNull Function1<? super String, Unit> function1, @NotNull Function1<? super String, Unit> function12) {
        return super.timeLimitPickerCreater(function0, i, function02, function03, charSequence, function1, function12);
    }

    public final void u0(@Nullable Bundle savedInstanceState, @Nullable TrackReplay externalReplay) {
        this.externalReplay = externalReplay;
        this.savedInstanceState = savedInstanceState;
        getMap$sport_impl_release().b(savedInstanceState);
        getMap$sport_impl_release().a(this.onMapLoadedListener);
        c1(getBestResult());
        getBackArrow().setOnClickListener(new View.OnClickListener() { // from class: com.oplus.aiunit.vision.onn
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TrackAniView.x0(this.i, view);
            }
        });
        o0();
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

    public final void y0() throws Throwable {
        TrackReplay trackReplay = this.trackReplay;
        if (trackReplay != null) {
            if (!trackReplay.getInited()) {
                trackReplay.X(new qr() { // from class: com.oplus.aiunit.vision.knn
                    @Override // com.oplus.aiunit.vision.qr
                    public final void run() {
                        TrackAniView.A0(this.a);
                    }
                });
                return;
            }
            f2b.o("track_ani", "map onEditMap  > ");
            us2 us2VarB = vs2.b(trackReplay.J(), oth.e(jf8.a()) / 10);
            Intrinsics.checkNotNullExpressionValue(us2VarB, "newLatLngBounds(...)");
            a aVar = this.googleMap;
            if (aVar != null) {
                aVar.d(us2VarB);
            }
            getUserInfoAvatar().animate().alpha(0.0f).start();
            getBackArrow().animate().alpha(0.0f).start();
            getUserInfoName().animate().alpha(0.0f).start();
            getUserInfoTime().animate().alpha(0.0f).start();
        }
    }

    public /* synthetic */ TrackAniView(Context context, AttributeSet attributeSet, int i, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i & 2) != 0 ? null : attributeSet);
    }

    @Override // com.heytap.sporthealth.blib.helper.ViewDsl
    public <T extends View> void pading(@NotNull T t, int i, int i2, int i3, int i4) {
        super.pading(t, i, i2, i3, i4);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    @JvmOverloads
    public TrackAniView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        LayoutInflater.from(context).inflate(R$layout.sports_view_track_animation, (ViewGroup) this, true);
        this.dp36 = oth.k(36);
        this.map = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.wmn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TrackAniView.l0(this.i);
            }
        });
        this.mapCover = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.xmn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TrackAniView.j0(this.i);
            }
        });
        this.backArrow = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ymn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TrackAniView.Y(this.i);
            }
        });
        this.userInfoName = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.zmn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TrackAniView.s1(this.i);
            }
        });
        this.userInfoAvatar = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.ann
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TrackAniView.r1(this.i);
            }
        });
        this.userInfoTime = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.bnn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TrackAniView.t1(this.i);
            }
        });
        this.sampleGroup = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.cnn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TrackAniView.L0(this.i);
            }
        });
        this.tvDistance = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.dnn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TrackAniView.i1(this.i);
            }
        });
        this.tvTime = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.enn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TrackAniView.o1(this.i);
            }
        });
        this.tvTimeTitle = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.fnn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TrackAniView.n1(this.i);
            }
        });
        this.tvPace = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.hnn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TrackAniView.k1(this.i);
            }
        });
        this.tvPaceTitle = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.snn
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TrackAniView.j1(this.i);
            }
        });
        this.tvCailor = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.aon
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TrackAniView.f1(this.i);
            }
        });
        this.tvCailorTitle = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.bon
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TrackAniView.e1(this.i);
            }
        });
        this.tvTimeing = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.con
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TrackAniView.q1(this.i);
            }
        });
        this.bestResult = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.don
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TrackAniView.Z(this.i);
            }
        });
        this.curveContainer = LazyKt.lazy(new Function0() { // from class: com.oplus.aiunit.vision.eon
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return TrackAniView.b0(this.i);
            }
        });
        this.tracks = CollectionsKt.emptyList();
        this.trackAnimationListener = new Function3() { // from class: com.oplus.aiunit.vision.fon
            @Override // kotlin.jvm.functions.Function3
            public final Object invoke(Object obj, Object obj2, Object obj3) {
                return TrackAniView.b1(this.i, ((Float) obj).floatValue(), ((Integer) obj2).intValue(), (Animator) obj3);
            }
        };
        this.onMapLoadedListener = new yfd() { // from class: com.oplus.aiunit.vision.gon
            @Override // com.oplus.aiunit.vision.yfd
            public final void b(com.google.android.gms.maps.a aVar) {
                TrackAniView.I0(this.a, aVar);
            }
        };
    }
}
