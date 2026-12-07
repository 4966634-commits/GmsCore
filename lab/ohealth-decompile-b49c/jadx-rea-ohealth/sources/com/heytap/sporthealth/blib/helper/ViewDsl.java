package com.heytap.sporthealth.blib.helper;

import android.R;
import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.graphics.Canvas;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.Space;
import android.widget.TextView;
import androidx.annotation.ColorInt;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.app.NotificationCompat;
import androidx.exifinterface.media.ExifInterface;
import androidx.health.connect.client.records.OvulationTestRecord;
import androidx.lifecycle.LifecycleCoroutineScope;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.lifecycle.LiveData;
import androidx.lifecycle.MediatorLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.COUIRecyclerView;
import com.coui.appcompat.bottomnavigation.COUINavigationView;
import com.coui.appcompat.button.COUIButton;
import com.coui.appcompat.checkbox.COUICheckBox;
import com.coui.appcompat.chip.COUIChip;
import com.coui.appcompat.completeview.COUICompleteStateView;
import com.coui.appcompat.dialog.COUIAlertDialogBuilder;
import com.coui.appcompat.edittext.COUICardMultiInputView;
import com.coui.appcompat.edittext.COUIInputView;
import com.coui.appcompat.floatingactionbutton.COUIFloatingButton;
import com.coui.appcompat.imageview.COUIRoundImageView;
import com.coui.appcompat.picker.COUINumberPicker;
import com.coui.appcompat.picker.COUITimeLimitPicker;
import com.coui.appcompat.picker.COUITimePicker;
import com.coui.appcompat.preference.COUICheckedLinearLayout;
import com.coui.appcompat.progressbar.COUICompProgressIndicator;
import com.coui.appcompat.progressbar.COUIHorizontalProgressBar;
import com.coui.appcompat.rotateview.COUIRotateView;
import com.google.android.material.timepicker.TimeModel;
import com.heytap.accessory.constant.Constants;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.databaseengineservice.db.table.DBTableConstants;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.base.base.BaseActivity;
import com.heytap.health.ui.R$string;
import com.heytap.sporthealth.blib.adapter.JVBrecvAdapter;
import com.heytap.sporthealth.blib.adapter.face.OnViewClickListener;
import com.heytap.sporthealth.blib.adapter.vb.JViewBean;
import com.heytap.sporthealth.blib.helper.ViewDsl;
import com.heytap.sporthealth.blib.weiget.IndicatorViewPager2;
import com.heytap.sporthealth.blib.weiget.ItemListAutoShapeCard;
import com.heytap.sporthealth.blib.weiget.JLinearLayoutManager;
import com.heytap.wearable.support.watchface.common.utils.SysFontMode;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.d3d;
import com.oplus.aiunit.vision.kpp;
import com.oplus.aiunit.vision.seh;
import com.oplus.aiunit.vision.t8n;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.zb2;
import com.oplus.anim.EffectiveAnimationView;
import com.support.appcompat.R$attr;
import com.support.preference.R$color;
import com.support.preference.R$style;
import com.support.rotateview.R$drawable;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.StringCompanionObject;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.flow.Flow;
import kotlinx.coroutines.flow.FlowCollector;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000\u0090\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\r\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001:\u0004Ë\u0001Ì\u0001JT\u0010\u000e\u001a\u00020\u000b\"\b\b\u0000\u0010\u0003*\u00020\u0002*\u00028\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010\b\u001a\u00020\u00072\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJJ\u0010\u0011\u001a\u00020\u000b\"\b\b\u0000\u0010\u0003*\u00020\u0002*\u00028\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\b\u0011\u0010\u0012JJ\u0010\u0013\u001a\u00020\u000b\"\b\b\u0000\u0010\u0003*\u00020\u0002*\u00028\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0012JB\u0010\u0017\u001a\u00020\u0015*\u00020\u00142\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0019\b\u0002\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\b\u0017\u0010\u0018JB\u0010\u001a\u001a\u00020\u0019*\u00020\u00142\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0019\b\u0002\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJB\u0010\u001d\u001a\u00020\u001c*\u00020\u00142\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0019\b\u0002\u0010\u0016\u001a\u0013\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ6\u0010 \u001a\u00020\u001f\"\b\b\u0000\u0010\u0003*\u00020\u0002*\u00028\u00002\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\u001f\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\b \u0010!J6\u0010#\u001a\u00020\u000b\"\b\b\u0000\u0010\u0003*\u00020\u0002*\u00028\u00002\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\b#\u0010$J6\u0010&\u001a\u00020\u000b\"\b\b\u0000\u0010\u0003*\u00020\u0002*\u00028\u00002\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\b&\u0010$J6\u0010(\u001a\u00020\u000b\"\b\b\u0000\u0010\u0003*\u00020\u0002*\u00028\u00002\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020'\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\b(\u0010$JJ\u0010*\u001a\u00020\u000b\"\b\b\u0000\u0010\u0003*\u00020\u0002*\u00028\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\b*\u0010\u0012JJ\u0010,\u001a\u00020+\"\b\b\u0000\u0010\u0003*\u00020\u0002*\u00028\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\b,\u0010-JJ\u0010.\u001a\u00020\u000b\"\b\b\u0000\u0010\u0003*\u00020\u0002*\u00028\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020)\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\b.\u0010\u0012J5\u00101\u001a\u00020\u0014*\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\f\u00100\u001a\b\u0012\u0004\u0012\u00020\u00140/H\u0016¢\u0006\u0004\b1\u00102J,\u00105\u001a\u00020\u000b*\u00020\u00022\u0017\u00104\u001a\u0013\u0012\u0004\u0012\u000203\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\b5\u0010$J,\u00107\u001a\u00020\u000b*\u00020\u00022\u0017\u00104\u001a\u0013\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\b7\u0010$J,\u00109\u001a\u00020\u000b*\u00020\u00022\u0017\u00104\u001a\u0013\u0012\u0004\u0012\u000208\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\b9\u0010$J,\u0010;\u001a\u00020\u000b*\u00020\u00022\u0017\u00104\u001a\u0013\u0012\u0004\u0012\u00020:\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\b;\u0010$J,\u0010=\u001a\u00020\u000b*\u00020\u00022\u0017\u00104\u001a\u0013\u0012\u0004\u0012\u00020<\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\b=\u0010$J,\u0010?\u001a\u00020\u000b*\u00020\u00022\u0017\u00104\u001a\u0013\u0012\u0004\u0012\u00020>\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\b?\u0010$J,\u0010A\u001a\u00020@*\u00020\u00022\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020@\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\bA\u0010BJP\u0010I\u001a\u00020\u000b*\u00020\u00022\u0010\b\u0002\u0010E\u001a\n\u0012\u0006\b\u0001\u0012\u00020D0C2\u0010\b\u0002\u0010G\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010F2\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020H\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\bI\u0010JJf\u0010L\u001a\u00020\u000b*\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\u001b\b\u0002\u0010\r\u001a\u0015\u0012\u0004\u0012\u00020K\u0012\u0004\u0012\u00020\u000b\u0018\u00010\t¢\u0006\u0002\b\f2\u000e\b\u0002\u0010E\u001a\b\u0012\u0004\u0012\u00020D0C2\u0010\b\u0002\u0010G\u001a\n\u0012\u0004\u0012\u00020D\u0018\u00010FH\u0016¢\u0006\u0004\bL\u0010MJG\u0010Q\u001a\u00020\u000b\"\b\b\u0000\u0010\u0003*\u00020\u0002*\u00028\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00042\b\b\u0002\u0010N\u001a\u00020\u00042\n\b\u0002\u0010P\u001a\u0004\u0018\u00010OH\u0016¢\u0006\u0004\bQ\u0010RJ,\u0010Q\u001a\u00020\u000b*\u00020\n2\u0017\u00104\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\bQ\u0010SJ8\u0010T\u001a\u00020\u000b\"\b\b\u0000\u0010\u0003*\u00020\u0002*\u00028\u00002\u0019\b\u0002\u00104\u001a\u0013\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\bT\u0010$J4\u0010U\u001a\u00020\u000b*\u00020\n2\u0006\u00101\u001a\u00020\u00142\u0017\u00104\u001a\u0013\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\bU\u0010VJ6\u0010X\u001a\u00020\u000b\"\b\b\u0000\u0010\u0003*\u00020\u0002*\u00028\u00002\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020W\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\bX\u0010$J>\u0010X\u001a\u00020\u000b\"\b\b\u0000\u0010\u0003*\u00020\u0002*\u00028\u00002\u0006\u0010Y\u001a\u00020\u00042\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020W\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\bX\u0010ZJ>\u0010]\u001a\u00020\u000b\"\b\b\u0000\u0010\u0003*\u00020\u0002*\u00028\u00002\u0006\u0010[\u001a\u00020\u00042\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020\\\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\b]\u0010ZJ6\u0010_\u001a\u00020\u000b\"\b\b\u0000\u0010\u0003*\u00020\u0002*\u00028\u00002\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020^\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\b_\u0010$J6\u0010a\u001a\u00020\u000b\"\b\b\u0000\u0010\u0003*\u00020\u0002*\u00028\u00002\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020`\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\ba\u0010$J@\u0010d\u001a\u00020\u000b\"\b\b\u0000\u0010\u0003*\u00020\u0002*\u00028\u00002\b\b\u0002\u0010b\u001a\u00020\u00042\u0017\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020c\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\bd\u0010ZJ6\u0010f\u001a\u00020\u000b\"\b\b\u0000\u0010\u0003*\u00020\u0014*\u00028\u00002\u0017\u00104\u001a\u0013\u0012\u0004\u0012\u00020e\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\bf\u0010gJL\u0010f\u001a\u00020\u000b\"\b\b\u0000\u0010\u0003*\u00020\u0014*\u00028\u00002\b\b\u0002\u0010i\u001a\u00020h2\b\b\u0001\u0010k\u001a\u00020j2\u0019\b\u0002\u00104\u001a\u0013\u0012\u0004\u0012\u00020e\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\bf\u0010lJB\u0010n\u001a\u00020m\"\b\b\u0000\u0010\u0003*\u00020\u0002*\u00028\u00002\b\b\u0002\u0010[\u001a\u00020\u00042\u0019\b\u0002\u0010\r\u001a\u0013\u0012\u0004\u0012\u00020m\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\bn\u0010oJ,\u0010q\u001a\u00020\u000b*\u00020p2\u0017\u00104\u001a\u0013\u0012\u0004\u0012\u00020e\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\bq\u0010rJ,\u0010s\u001a\u00020\u000b*\u00020p2\u0017\u00104\u001a\u0013\u0012\u0004\u0012\u00020e\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\bs\u0010rJ6\u0010t\u001a\u00020\u000b\"\b\b\u0000\u0010\u0003*\u00020\u0014*\u00028\u00002\u0017\u00104\u001a\u0013\u0012\u0004\u0012\u00020p\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0004\bt\u0010gJ1\u0010w\u001a\u00020\u000b\"\b\b\u0000\u0010\u0003*\u00020\u0014*\u00028\u00002\b\b\u0002\u0010u\u001a\u00020\u00042\b\b\u0002\u0010v\u001a\u00020\u0004H\u0016¢\u0006\u0004\bw\u0010xJE\u0010w\u001a\u00020\u000b\"\b\b\u0000\u0010\u0003*\u00020\u0014*\u00028\u00002\b\b\u0002\u0010y\u001a\u00020\u00042\b\b\u0002\u0010z\u001a\u00020\u00042\b\b\u0002\u0010{\u001a\u00020\u00042\b\b\u0002\u0010|\u001a\u00020\u0004H\u0016¢\u0006\u0004\bw\u0010}JH\u0010\u0080\u0001\u001a\u00020\u000b\"\b\b\u0000\u0010\u0003*\u00020\u0002*\u00028\u00002\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0017\u0010\u007f\u001a\u0013\u0012\u0004\u0012\u00020~\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0005\b\u0080\u0001\u0010\u0012JA\u0010\u0080\u0001\u001a\u00020\u000b\"\b\b\u0000\u0010\u0003*\u00020\u0002*\u00028\u00002\u0006\u0010P\u001a\u00020O2\u0017\u0010\u007f\u001a\u0013\u0012\u0004\u0012\u00020~\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0006\b\u0080\u0001\u0010\u0081\u0001J1\u0010\u0084\u0001\u001a\u00020\u0014*\u00030\u0082\u00012\u0018\u0010\u0083\u0001\u001a\u0013\u0012\u0004\u0012\u00020+\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0017¢\u0006\u0006\b\u0084\u0001\u0010\u0085\u0001J`\u0010\u0084\u0001\u001a\u00020\u000b*\u00020+2\u000f\u0010\u0088\u0001\u001a\n\u0012\u0005\u0012\u00030\u0087\u00010\u0086\u00012\u0013\b\u0002\u0010\u008a\u0001\u001a\f\u0012\u0005\u0012\u00030\u0089\u0001\u0018\u00010\u0086\u00012\u0013\b\u0002\u0010\u008b\u0001\u001a\f\u0012\u0005\u0012\u00030\u0089\u0001\u0018\u00010\u0086\u00012\r\u0010\u008c\u0001\u001a\b\u0012\u0004\u0012\u00020\u000b0/H\u0017¢\u0006\u0006\b\u0084\u0001\u0010\u008d\u0001JI\u0010\u0091\u0001\u001a\t\u0012\u0004\u0012\u00028\u00010\u0086\u0001\"\u0005\b\u0000\u0010\u008e\u0001\"\u0005\b\u0001\u0010\u008f\u0001*\t\u0012\u0004\u0012\u00028\u00000\u0086\u00012\u0015\u0010\u0090\u0001\u001a\u0010\u0012\u0004\u0012\u00028\u0000\u0012\u0006\u0012\u0004\u0018\u00018\u00010\tH\u0016¢\u0006\u0006\b\u0091\u0001\u0010\u0092\u0001JH\u0010\u0094\u0001\u001a\u000b\u0012\u0006\u0012\u0004\u0018\u00018\u00000\u0086\u0001\"\u0005\b\u0000\u0010\u0093\u0001\"\u0004\b\u0001\u0010\u0003*\t\u0012\u0004\u0012\u00028\u00010\u0086\u00012\u0013\u0010\u0090\u0001\u001a\u000e\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00000\tH\u0016¢\u0006\u0006\b\u0094\u0001\u0010\u0092\u0001J\u0017\u0010\u0096\u0001\u001a\u00020\u0004*\u00030\u0095\u0001H\u0016¢\u0006\u0006\b\u0096\u0001\u0010\u0097\u0001J\u0017\u0010\u0098\u0001\u001a\u00020\u0004*\u00030\u0095\u0001H\u0016¢\u0006\u0006\b\u0098\u0001\u0010\u0097\u0001J\u0017\u0010\u0099\u0001\u001a\u00020\u0004*\u00030\u0095\u0001H\u0016¢\u0006\u0006\b\u0099\u0001\u0010\u0097\u0001J\u0017\u0010\u009a\u0001\u001a\u00020\u0004*\u00030\u0095\u0001H\u0016¢\u0006\u0006\b\u009a\u0001\u0010\u0097\u0001J\u0016\u0010\u009b\u0001\u001a\u00020\u000b*\u00020@H\u0016¢\u0006\u0006\b\u009b\u0001\u0010\u009c\u0001J\u0016\u0010\u009d\u0001\u001a\u00020\u000b*\u00020@H\u0016¢\u0006\u0006\b\u009d\u0001\u0010\u009c\u0001J \u0010\u009f\u0001\u001a\u00020\u000b*\u00020@2\b\u0010\u009e\u0001\u001a\u00030\u0087\u0001H\u0016¢\u0006\u0006\b\u009f\u0001\u0010 \u0001J\"\u0010¡\u0001\u001a\u00020\u000b*\u00020@2\n\b\u0002\u0010[\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0006\b¡\u0001\u0010¢\u0001J\"\u0010£\u0001\u001a\u00020\u000b*\u00020@2\n\b\u0002\u0010[\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0006\b£\u0001\u0010¢\u0001JV\u0010ª\u0001\u001a\u00020\u000b*\u00030¤\u00012\b\u0010¥\u0001\u001a\u00030\u0087\u00012\n\b\u0002\u0010¦\u0001\u001a\u00030\u0087\u00012\n\b\u0002\u0010§\u0001\u001a\u00030\u0087\u00012\u001b\b\u0002\u0010©\u0001\u001a\u0014\u0012\u0005\u0012\u00030¨\u0001\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\fH\u0016¢\u0006\u0006\bª\u0001\u0010«\u0001Jy\u0010²\u0001\u001a\u0014\u0012\u0005\u0012\u00030¨\u0001\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f2\u0019\u0010\u00ad\u0001\u001a\u0014\u0012\u0005\u0012\u00030¬\u0001\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f2\n\b\u0002\u0010¯\u0001\u001a\u00030®\u00012\u0015\b\u0002\u0010°\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000b0\t2\u0015\b\u0002\u0010±\u0001\u001a\u000e\u0012\u0004\u0012\u00020\u0001\u0012\u0004\u0012\u00020\u000b0\tH\u0016¢\u0006\u0006\b²\u0001\u0010³\u0001JÇ\u0001\u0010º\u0001\u001a\u0014\u0012\u0005\u0012\u00030¨\u0001\u0012\u0004\u0012\u00020\u000b0\t¢\u0006\u0002\b\f2\u001a\u0010µ\u0001\u001a\u0015\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040´\u00010/2\t\b\u0002\u0010¶\u0001\u001a\u00020\u00042\u001e\b\u0002\u0010·\u0001\u001a\u0017\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040´\u0001\u0018\u00010/2\u001e\b\u0002\u0010¸\u0001\u001a\u0017\u0012\u0011\u0012\u000f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040´\u0001\u0018\u00010/2\n\b\u0002\u0010¯\u0001\u001a\u00030®\u00012\u0016\b\u0002\u0010°\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0087\u0001\u0012\u0004\u0012\u00020\u000b0\t2\u0016\b\u0002\u0010¹\u0001\u001a\u000f\u0012\u0005\u0012\u00030\u0087\u0001\u0012\u0004\u0012\u00020\u000b0\tH\u0016¢\u0006\u0006\bº\u0001\u0010»\u0001J$\u0010¼\u0001\u001a\u000f\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040´\u0001*\u00030\u0087\u0001H\u0016¢\u0006\u0006\b¼\u0001\u0010½\u0001J3\u0010Á\u0001\u001a\u00020\u000b\"\u0004\b\u0000\u0010\u0003*\t\u0012\u0004\u0012\u00028\u00000¾\u00012\u000e\u0010À\u0001\u001a\t\u0012\u0004\u0012\u00028\u00000¿\u0001H\u0016¢\u0006\u0006\bÁ\u0001\u0010Â\u0001J\u001e\u0010Ã\u0001\u001a\u00020\u000b*\u00020\u00022\u0006\u00101\u001a\u00020\u0014H\u0002¢\u0006\u0006\bÃ\u0001\u0010Ä\u0001J?\u0010É\u0001\u001a\u00020\u000b2+\u0010È\u0001\u001a&\b\u0001\u0012\u0005\u0012\u00030Æ\u0001\u0012\u000b\u0012\t\u0012\u0004\u0012\u00020\u000b0Ç\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u00010Å\u0001¢\u0006\u0002\b\fH\u0002¢\u0006\u0006\bÉ\u0001\u0010Ê\u0001¨\u0006Í\u0001À\u0006\u0003"}, d2 = {"Lcom/heytap/sporthealth/blib/helper/ViewDsl;", "", "Landroid/view/ViewGroup;", ExifInterface.GPS_DIRECTION_TRUE, "", "width", DBTableConstants.DBFamilyMemberInfoTable.HEIGHT, "", "weight", "Lkotlin/Function1;", "Landroid/widget/LinearLayout;", "", "Lkotlin/ExtensionFunctionType;", DataCollection.CONTENT, "linearlayout", "(Landroid/view/ViewGroup;IIFLkotlin/jvm/functions/Function1;)V", "Lcom/coui/appcompat/progressbar/COUIHorizontalProgressBar;", "horizontalProgressBar", "(Landroid/view/ViewGroup;IILkotlin/jvm/functions/Function1;)V", "autoShapeCard", "Landroid/view/View;", "Landroid/widget/LinearLayout$LayoutParams;", Constants.EXTRA_PARAMS, "linearParam", "(Landroid/view/View;IILkotlin/jvm/functions/Function1;)Landroid/widget/LinearLayout$LayoutParams;", "Landroid/widget/FrameLayout$LayoutParams;", "frameLayoutParam", "(Landroid/view/View;IILkotlin/jvm/functions/Function1;)Landroid/widget/FrameLayout$LayoutParams;", "Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;", "constraintLayoutParam", "(Landroid/view/View;IILkotlin/jvm/functions/Function1;)Landroidx/constraintlayout/widget/ConstraintLayout$LayoutParams;", "Lcom/coui/appcompat/rotateview/COUIRotateView;", "rotate", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)Lcom/coui/appcompat/rotateview/COUIRotateView;", "Lcom/coui/appcompat/picker/COUITimePicker;", "timePicker", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)V", "Lcom/coui/appcompat/picker/COUITimeLimitPicker;", "timeLimitPicker", "Lcom/oplus/anim/EffectiveAnimationView;", "lottie", "Lcom/coui/appcompat/preference/COUICheckedLinearLayout;", "column", "Landroid/widget/FrameLayout;", "box", "(Landroid/view/ViewGroup;IILkotlin/jvm/functions/Function1;)Landroid/widget/FrameLayout;", "row", "Lkotlin/Function0;", "supplyer", "view", "(Landroid/view/ViewGroup;IILkotlin/jvm/functions/Function0;)Landroid/view/View;", "Lcom/coui/appcompat/completeview/COUICompleteStateView;", DBTableConstants.BreathRateTable.CONFIG, "resultStateView", "Landroid/widget/ImageView;", "icon", "Lcom/coui/appcompat/imageview/COUIRoundImageView;", "couiImageView", "Lcom/coui/appcompat/edittext/COUICardMultiInputView;", "multiInputView", "Lcom/coui/appcompat/edittext/COUIInputView;", "inputView", "Landroid/widget/EditText;", "editTextView", "Landroid/widget/TextView;", "textView", "(Landroid/view/ViewGroup;Lkotlin/jvm/functions/Function1;)Landroid/widget/TextView;", "", "Lcom/heytap/sporthealth/blib/adapter/vb/JViewBean;", "defList", "Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;", "listener", "Landroidx/recyclerview/widget/COUIRecyclerView;", "recycleView", "(Landroid/view/ViewGroup;Ljava/util/List;Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;Lkotlin/jvm/functions/Function1;)V", "Lcom/heytap/sporthealth/blib/weiget/IndicatorViewPager2;", "indicatorViewPager", "(Landroid/view/ViewGroup;IILkotlin/jvm/functions/Function1;Ljava/util/List;Lcom/heytap/sporthealth/blib/adapter/face/OnViewClickListener;)V", "color", "Landroid/view/ViewGroup$LayoutParams;", "layoutParams", "spacer", "(Landroid/view/ViewGroup;IIILandroid/view/ViewGroup$LayoutParams;)V", "(Landroid/widget/LinearLayout;Lkotlin/jvm/functions/Function1;)V", "line", "add", "(Landroid/widget/LinearLayout;Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "Lcom/coui/appcompat/button/COUIButton;", "button", "defStyleAttr", "(Landroid/view/ViewGroup;ILkotlin/jvm/functions/Function1;)V", "size", "Lcom/coui/appcompat/chip/COUIChip;", "chip", "Lcom/coui/appcompat/floatingactionbutton/COUIFloatingButton;", "floatingButton", "Lcom/coui/appcompat/bottomnavigation/COUINavigationView;", NotificationCompat.CATEGORY_NAVIGATION, "couiLoadingType", "Lcom/coui/appcompat/progressbar/COUICompProgressIndicator;", "loading", "Landroid/graphics/drawable/GradientDrawable;", "background", "(Landroid/view/View;Lkotlin/jvm/functions/Function1;)V", "Landroid/graphics/drawable/GradientDrawable$Orientation;", "orientation", "", "colors", "(Landroid/view/View;Landroid/graphics/drawable/GradientDrawable$Orientation;[ILkotlin/jvm/functions/Function1;)V", "Lcom/coui/appcompat/checkbox/COUICheckBox;", "checkBox", "(Landroid/view/ViewGroup;ILkotlin/jvm/functions/Function1;)Lcom/coui/appcompat/checkbox/COUICheckBox;", "Landroid/graphics/drawable/StateListDrawable;", "active", "(Landroid/graphics/drawable/StateListDrawable;Lkotlin/jvm/functions/Function1;)V", "default", "backgroundSelector", "horizontal", "vertical", "pading", "(Landroid/view/View;II)V", TtmlNode.LEFT, "top", TtmlNode.RIGHT, "bottom", "(Landroid/view/View;IIII)V", "Lcom/heytap/sporthealth/blib/helper/ViewDsl$a;", "drawScope", "canvas", "(Landroid/view/ViewGroup;Landroid/view/ViewGroup$LayoutParams;Lkotlin/jvm/functions/Function1;)V", "Lcom/heytap/health/base/base/BaseActivity;", "bottomContent", "bottomButton", "(Lcom/heytap/health/base/base/BaseActivity;Lkotlin/jvm/functions/Function1;)Landroid/view/View;", "Landroidx/lifecycle/LiveData;", "", "buttonText", "", XmlReader.VALUE_ENABLE, "visibility", "onClick", "(Landroid/widget/FrameLayout;Landroidx/lifecycle/LiveData;Landroidx/lifecycle/LiveData;Landroidx/lifecycle/LiveData;Lkotlin/jvm/functions/Function0;)V", "X", "Y", "transform", "mapChangeNoNull", "(Landroidx/lifecycle/LiveData;Lkotlin/jvm/functions/Function1;)Landroidx/lifecycle/LiveData;", "R", "observerOne", "Landroid/content/Context;", "themeColor", "(Landroid/content/Context;)I", "errorColor", "themeBgColor", "summaryColor", "fontMedium", "(Landroid/widget/TextView;)V", "fontRegular", "family", TtmlNode.ATTR_TTS_FONT_FAMILY, "(Landroid/widget/TextView;Ljava/lang/String;)V", "preferenceTitleStyle", "(Landroid/widget/TextView;Ljava/lang/Float;)V", "preferenceSummaryStyle", "Landroid/app/Activity;", DBHealthReviewPlan.TITLE, "message", OvulationTestRecord.Result.NEGATIVE, "Lcom/coui/appcompat/dialog/COUIAlertDialogBuilder;", "dialogCreater", "showCOUIAlertDialog", "(Landroid/app/Activity;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "Lcom/coui/appcompat/picker/COUINumberPicker;", "picker", "", OvulationTestRecord.Result.POSITIVE, "onScrollListener", "onValueSelected", "valuePickerCreater", "(Lkotlin/jvm/functions/Function1;Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;", "Lkotlin/Pair;", "currentTime", "minuteStep", "coerceAtLeast", "coerceAtMost", "onTimeSelected", "timeLimitPickerCreater", "(Lkotlin/jvm/functions/Function0;ILkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljava/lang/CharSequence;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;)Lkotlin/jvm/functions/Function1;", "toHourMinute", "(Ljava/lang/String;)Lkotlin/Pair;", "Lkotlinx/coroutines/flow/Flow;", "Lkotlinx/coroutines/flow/FlowCollector;", "collector", "observe", "(Lkotlinx/coroutines/flow/Flow;Lkotlinx/coroutines/flow/FlowCollector;)V", "y4", "(Landroid/view/ViewGroup;Landroid/view/View;)V", "Lkotlin/Function2;", "Lkotlinx/coroutines/CoroutineScope;", "Lkotlin/coroutines/Continuation;", "block", "d5", "(Lkotlin/jvm/functions/Function2;)V", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "CanvasView", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nWidgetExt.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WidgetExt.kt\ncom/heytap/sporthealth/blib/helper/ViewDsl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 UIConfig.kt\ncom/heytap/sporthealth/blib/helper/UIConfigKt\n+ 4 View.kt\nandroidx/core/view/ViewKt\n*L\n1#1,783:1\n1#2:784\n200#3:785\n200#3:788\n256#4,2:786\n*S KotlinDebug\n*F\n+ 1 WidgetExt.kt\ncom/heytap/sporthealth/blib/helper/ViewDsl\n*L\n756#1:785\n468#1:788\n470#1:786,2\n*E\n"})
/* loaded from: classes10.dex */
public interface ViewDsl {

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ/\u0010\u0011\u001a\u00020\u00102\u0006\u0010\f\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\b2\u0006\u0010\u000f\u001a\u00020\bH\u0014¢\u0006\u0004\b\u0011\u0010\u0012J\u0017\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0014¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001b"}, d2 = {"Lcom/heytap/sporthealth/blib/helper/ViewDsl$CanvasView;", "Landroid/view/View;", "Landroid/content/Context;", "context", "Lcom/heytap/sporthealth/blib/helper/ViewDsl$a;", "drawScope", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Lcom/heytap/sporthealth/blib/helper/ViewDsl$a;Landroid/util/AttributeSet;I)V", "w", CmcdData.STREAMING_FORMAT_HLS, "oldw", "oldh", "", "onSizeChanged", "(IIII)V", "Landroid/graphics/Canvas;", "canvas", "onDraw", "(Landroid/graphics/Canvas;)V", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Lcom/heytap/sporthealth/blib/helper/ViewDsl$a;", "getDrawScope", "()Lcom/heytap/sporthealth/blib/helper/ViewDsl$a;", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    @SuppressLint({"ViewConstructor"})
    public static final class CanvasView extends View {

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final a drawScope;

        public /* synthetic */ CanvasView(Context context, a aVar, AttributeSet attributeSet, int i, int i2, DefaultConstructorMarker defaultConstructorMarker) {
            this(context, aVar, (i2 & 4) != 0 ? null : attributeSet, (i2 & 8) != 0 ? 0 : i);
        }

        @NotNull
        public final a getDrawScope() {
            return this.drawScope;
        }

        @Override // android.view.View
        public void onDraw(@NotNull Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            this.drawScope.d(canvas);
        }

        @Override // android.view.View
        public void onSizeChanged(int w, int h, int oldw, int oldh) {
            super.onSizeChanged(w, h, oldw, oldh);
            this.drawScope.f(this);
            this.drawScope.getSize().right = w;
            this.drawScope.getSize().bottom = h;
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        @JvmOverloads
        public CanvasView(@NotNull Context context, @NotNull a drawScope, @Nullable AttributeSet attributeSet, int i) {
            super(context, attributeSet, i);
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(drawScope, "drawScope");
            this.drawScope = drawScope;
        }
    }

    @StabilityInferred(parameters = 0)
    @Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bR\u0017\u0010\u000e\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR.\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00060\u000f8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0015R$\u0010\u001d\u001a\u0004\u0018\u00010\u00178\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a\"\u0004\b\u001b\u0010\u001c¨\u0006\u001e"}, d2 = {"Lcom/heytap/sporthealth/blib/helper/ViewDsl$a;", "", "<init>", "()V", "Landroid/graphics/Canvas;", "canvas", "", "d", "(Landroid/graphics/Canvas;)V", "Landroid/graphics/RectF;", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "Landroid/graphics/RectF;", "c", "()Landroid/graphics/RectF;", "size", "Lkotlin/Function1;", "b", "Lkotlin/jvm/functions/Function1;", "getDrawIntoCanvas", "()Lkotlin/jvm/functions/Function1;", "e", "(Lkotlin/jvm/functions/Function1;)V", "drawIntoCanvas", "Lcom/heytap/sporthealth/blib/helper/ViewDsl$CanvasView;", "Lcom/heytap/sporthealth/blib/helper/ViewDsl$CanvasView;", "getView", "()Lcom/heytap/sporthealth/blib/helper/ViewDsl$CanvasView;", "f", "(Lcom/heytap/sporthealth/blib/helper/ViewDsl$CanvasView;)V", "view", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final RectF size = new RectF(0.0f, 0.0f, 0.0f, 0.0f);

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public Function1<? super Canvas, Unit> drawIntoCanvas = new Function1() { // from class: com.oplus.aiunit.vision.alo
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewDsl.a.b((Canvas) obj);
            }
        };

        /* renamed from: c, reason: from kotlin metadata */
        @Nullable
        public CanvasView view;

        public static final Unit b(Canvas it) {
            Intrinsics.checkNotNullParameter(it, "it");
            return Unit.INSTANCE;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final RectF getSize() {
            return this.size;
        }

        public final void d(@NotNull Canvas canvas) {
            Intrinsics.checkNotNullParameter(canvas, "canvas");
            this.drawIntoCanvas.invoke(canvas);
        }

        public final void e(@NotNull Function1<? super Canvas, Unit> function1) {
            Intrinsics.checkNotNullParameter(function1, "<set-?>");
            this.drawIntoCanvas = function1;
        }

        public final void f(@Nullable CanvasView canvasView) {
            this.view = canvasView;
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public final /* synthetic */ Function0<Unit> i;

        public b(Function0<Unit> function0) {
            this.i = function0;
        }

        @Override // com.oplus.aiunit.vision.a04
        public final void accept(Object it) {
            Intrinsics.checkNotNullParameter(it, "it");
            this.i.invoke();
        }
    }

    static Unit B4(COUIButton cOUIButton, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        cOUIButton.setVisibility(bool.booleanValue() ? 0 : 8);
        return Unit.INSTANCE;
    }

    static /* synthetic */ void B8(ViewDsl viewDsl, ViewGroup viewGroup, int i, int i2, Function1 function1, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: row");
        }
        if ((i3 & 1) != 0) {
            i = -1;
        }
        if ((i3 & 2) != 0) {
            i2 = -2;
        }
        viewDsl.row(viewGroup, i, i2, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ COUICheckBox C0(ViewDsl viewDsl, ViewGroup viewGroup, int i, Function1 function1, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: checkBox");
        }
        if ((i2 & 1) != 0) {
            i = -2;
        }
        if ((i2 & 2) != 0) {
            function1 = new Function1() { // from class: com.oplus.aiunit.vision.qko
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ViewDsl.p4((COUICheckBox) obj2);
                }
            };
        }
        return viewDsl.checkBox(viewGroup, i, function1);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void C5(ViewDsl viewDsl, View view, GradientDrawable.Orientation orientation, int[] iArr, Function1 function1, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: background");
        }
        if ((i & 1) != 0) {
            orientation = GradientDrawable.Orientation.TOP_BOTTOM;
        }
        if ((i & 4) != 0) {
            function1 = new Function1() { // from class: com.oplus.aiunit.vision.lko
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ViewDsl.I5((GradientDrawable) obj2);
                }
            };
        }
        viewDsl.background(view, orientation, iArr, function1);
    }

    static /* synthetic */ Function1 C7(ViewDsl viewDsl, Function0 function0, int i, Function0 function02, Function0 function03, CharSequence charSequence, Function1 function1, Function1 function12, int i2, Object obj) {
        if (obj == null) {
            return viewDsl.timeLimitPickerCreater(function0, (i2 & 2) != 0 ? 1 : i, (i2 & 4) != 0 ? null : function02, (i2 & 8) == 0 ? function03 : null, (i2 & 16) != 0 ? w0h.j(R$string.lib_ui_save) : charSequence, (i2 & 32) != 0 ? new Function1() { // from class: com.oplus.aiunit.vision.oko
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ViewDsl.J1((String) obj2);
                }
            } : function1, (i2 & 64) != 0 ? new Function1() { // from class: com.oplus.aiunit.vision.pko
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ViewDsl.p3((String) obj2);
                }
            } : function12);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: timeLimitPickerCreater");
    }

    static Unit D2(final ViewDsl viewDsl, final LiveData liveData, final LiveData liveData2, final LiveData liveData3, final Function0 function0, FrameLayout box) {
        Intrinsics.checkNotNullParameter(box, "$this$box");
        Context context = box.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        int iThemeBgColor = viewDsl.themeBgColor(context);
        Context context2 = box.getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C5(viewDsl, box, null, new int[]{0, iThemeBgColor, viewDsl.themeBgColor(context2)}, null, 5, null);
        viewDsl.button(box, new Function1() { // from class: com.oplus.aiunit.vision.yko
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewDsl.y2(liveData, liveData2, liveData3, viewDsl, function0, (COUIButton) obj);
            }
        });
        w5(viewDsl, box, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.zko
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewDsl.o5((FrameLayout.LayoutParams) obj);
            }
        }, 3, null);
        return Unit.INSTANCE;
    }

    static void D4(Function1 function1, Ref.IntRef intRef, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        function1.invoke(Integer.valueOf(intRef.element));
    }

    static /* synthetic */ void D6(ViewDsl viewDsl, ViewGroup viewGroup, int i, int i2, float f, Function1 function1, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: linearlayout");
        }
        if ((i3 & 1) != 0) {
            i = -2;
        }
        if ((i3 & 2) != 0) {
            i2 = -2;
        }
        if ((i3 & 4) != 0) {
            f = 0.0f;
        }
        viewDsl.linearlayout(viewGroup, i, i2, f, function1);
    }

    static String D7(int i, int i2) {
        return d3d.h(i2 * i, 2);
    }

    static /* synthetic */ void E0(ViewDsl viewDsl, ViewGroup viewGroup, int i, int i2, Function1 function1, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: column");
        }
        if ((i3 & 1) != 0) {
            i = -1;
        }
        if ((i3 & 2) != 0) {
            i2 = -2;
        }
        viewDsl.column(viewGroup, i, i2, function1);
    }

    static /* synthetic */ void F4(ViewDsl viewDsl, TextView textView, Float f, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: preferenceTitleStyle");
        }
        if ((i & 1) != 0) {
            f = null;
        }
        viewDsl.preferenceTitleStyle(textView, f);
    }

    static void F6(Ref.ObjectRef objectRef, Function1 function1, DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
        if (t8n.b((CharSequence) objectRef.element)) {
            return;
        }
        function1.invoke(objectRef.element);
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ Function1 H3(ViewDsl viewDsl, Function1 function1, CharSequence charSequence, Function1 function12, Function1 function13, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: valuePickerCreater");
        }
        if ((i & 2) != 0) {
            charSequence = w0h.j(R$string.lib_ui_save);
        }
        if ((i & 4) != 0) {
            function12 = new Function1() { // from class: com.oplus.aiunit.vision.mko
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ViewDsl.h6(obj2);
                }
            };
        }
        if ((i & 8) != 0) {
            function13 = new Function1() { // from class: com.oplus.aiunit.vision.nko
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ViewDsl.i5(obj2);
                }
            };
        }
        return viewDsl.valuePickerCreater(function1, charSequence, function12, function13);
    }

    static Unit H8(COUIButton cOUIButton, Boolean bool) {
        Intrinsics.checkNotNull(bool);
        cOUIButton.setEnabled(bool.booleanValue());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ LinearLayout.LayoutParams I1(ViewDsl viewDsl, View view, int i, int i2, Function1 function1, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: linearParam");
        }
        if ((i3 & 1) != 0) {
            i = -1;
        }
        if ((i3 & 2) != 0) {
            i2 = -2;
        }
        if ((i3 & 4) != 0) {
            function1 = new Function1() { // from class: com.oplus.aiunit.vision.fko
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ViewDsl.e2((LinearLayout.LayoutParams) obj2);
                }
            };
        }
        return viewDsl.linearParam(view, i, i2, function1);
    }

    static Unit I5(GradientDrawable gradientDrawable) {
        Intrinsics.checkNotNullParameter(gradientDrawable, "<this>");
        return Unit.INSTANCE;
    }

    static Unit J1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    static void J4(COUITimeLimitPicker.i iVar, COUINumberPicker cOUINumberPicker, Ref.IntRef intRef, int i, Ref.IntRef intRef2, int i2, int i3, COUITimeLimitPicker cOUITimeLimitPicker, int i4, int i5) {
        R3(intRef, cOUINumberPicker, i, intRef2, i2, i3, i4);
        iVar.a(cOUITimeLimitPicker, i4, cOUINumberPicker.getValue());
    }

    static /* synthetic */ void M4(ViewDsl viewDsl, TextView textView, Float f, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: preferenceSummaryStyle");
        }
        if ((i & 1) != 0) {
            f = null;
        }
        viewDsl.preferenceSummaryStyle(textView, f);
    }

    static /* synthetic */ FrameLayout M9(ViewDsl viewDsl, ViewGroup viewGroup, int i, int i2, Function1 function1, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: box");
        }
        if ((i3 & 1) != 0) {
            i = -1;
        }
        if ((i3 & 2) != 0) {
            i2 = -2;
        }
        return viewDsl.box(viewGroup, i, i2, function1);
    }

    static Unit N3(COUIAlertDialogBuilder cOUIAlertDialogBuilder) {
        Intrinsics.checkNotNullParameter(cOUIAlertDialogBuilder, "<this>");
        return Unit.INSTANCE;
    }

    static void R3(Ref.IntRef intRef, COUINumberPicker cOUINumberPicker, int i, Ref.IntRef intRef2, int i2, int i3, int i4) {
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

    static String R6(int i) {
        if (i == 24) {
            i = 0;
        }
        return d3d.h(i, 2);
    }

    static /* synthetic */ void S8(ViewDsl viewDsl, ViewGroup viewGroup, int i, int i2, int i3, ViewGroup.LayoutParams layoutParams, int i4, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: spacer");
        }
        if ((i4 & 1) != 0) {
            i = -2;
        }
        if ((i4 & 2) != 0) {
            i2 = -2;
        }
        if ((i4 & 4) != 0) {
            i3 = 0;
        }
        if ((i4 & 8) != 0) {
            layoutParams = null;
        }
        viewDsl.spacer(viewGroup, i, i2, i3, layoutParams);
    }

    static Unit U4(FrameLayout.LayoutParams frameLayoutParam) {
        Intrinsics.checkNotNullParameter(frameLayoutParam, "$this$frameLayoutParam");
        frameLayoutParam.gravity = 81;
        return Unit.INSTANCE;
    }

    static Unit U5(MediatorLiveData mediatorLiveData, Function1 function1, Object obj) {
        T value = mediatorLiveData.getValue();
        Object objInvoke = function1.invoke(obj);
        if (!Intrinsics.areEqual(value, objInvoke) || objInvoke == null) {
            mediatorLiveData.setValue(objInvoke);
        }
        return Unit.INSTANCE;
    }

    static Unit V1(FrameLayout.LayoutParams frameLayoutParam) {
        Intrinsics.checkNotNullParameter(frameLayoutParam, "$this$frameLayoutParam");
        frameLayoutParam.gravity = 80;
        frameLayoutParam.topMargin = w0h.b(16.0f);
        frameLayoutParam.bottomMargin = w0h.b(24.0f);
        frameLayoutParam.leftMargin = w0h.b(32.0f);
        frameLayoutParam.rightMargin = w0h.b(32.0f);
        return Unit.INSTANCE;
    }

    static Unit V4(BaseActivity baseActivity, Function1 function1, ViewDsl viewDsl, FrameLayout box) {
        Intrinsics.checkNotNullParameter(box, "$this$box");
        baseActivity.handleContentView(box);
        function1.invoke(box);
        w5(viewDsl, box, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.xko
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewDsl.U4((FrameLayout.LayoutParams) obj);
            }
        }, 3, null);
        baseActivity.handleContentView(box);
        return Unit.INSTANCE;
    }

    static Unit Y4(Function1 function1, MediatorLiveData mediatorLiveData, Object obj) {
        Object objInvoke = function1.invoke(obj);
        if (objInvoke != null && !Intrinsics.areEqual(objInvoke, mediatorLiveData.getValue())) {
            mediatorLiveData.setValue(objInvoke);
        }
        return Unit.INSTANCE;
    }

    static Unit e2(LinearLayout.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "<this>");
        return Unit.INSTANCE;
    }

    static /* synthetic */ View f4(ViewDsl viewDsl, ViewGroup viewGroup, int i, int i2, Function0 function0, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: view");
        }
        if ((i3 & 1) != 0) {
            i = -2;
        }
        if ((i3 & 2) != 0) {
            i2 = -2;
        }
        return viewDsl.view(viewGroup, i, i2, function0);
    }

    static void g2(Ref.IntRef intRef, Function1 function1, COUINumberPicker cOUINumberPicker, int i, int i2) {
        intRef.element = i2;
        function1.invoke(Integer.valueOf(i2));
    }

    /* JADX WARN: Type inference failed for: r3v5, types: [T, java.lang.Object, java.lang.String] */
    static void g9(int i, Ref.ObjectRef objectRef, Function1 function1, COUITimeLimitPicker cOUITimeLimitPicker, int i2, int i3) {
        StringCompanionObject stringCompanionObject = StringCompanionObject.INSTANCE;
        Locale locale = Locale.US;
        String str = String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(i2)}, 1));
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        String str2 = String.format(locale, TimeModel.ZERO_LEADING_NUMBER_FORMAT, Arrays.copyOf(new Object[]{Integer.valueOf(i3 * i)}, 1));
        Intrinsics.checkNotNullExpressionValue(str2, "format(...)");
        ?? r3 = str + ":" + str2;
        objectRef.element = r3;
        function1.invoke(r3);
    }

    static Unit h6(Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    static Unit i5(Object it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ void j2(ViewDsl viewDsl, FrameLayout frameLayout, LiveData liveData, LiveData liveData2, LiveData liveData3, Function0 function0, int i, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bottomButton");
        }
        if ((i & 2) != 0) {
            liveData2 = null;
        }
        if ((i & 4) != 0) {
            liveData3 = null;
        }
        viewDsl.bottomButton(frameLayout, liveData, liveData2, liveData3, function0);
    }

    static void j6(DialogInterface dialogInterface, int i) {
        dialogInterface.dismiss();
    }

    static Unit k3(Function1 function1, CharSequence charSequence, final Function1 function12, final Function1 function13, COUIAlertDialogBuilder cOUIAlertDialogBuilder) {
        Intrinsics.checkNotNullParameter(cOUIAlertDialogBuilder, "<this>");
        COUINumberPicker cOUINumberPicker = new COUINumberPicker(cOUIAlertDialogBuilder.getContext());
        cOUINumberPicker.setHasBackground(true);
        cOUINumberPicker.setUnitText("");
        function1.invoke(cOUINumberPicker);
        final Ref.IntRef intRef = new Ref.IntRef();
        intRef.element = cOUINumberPicker.getValue();
        cOUINumberPicker.setOnValueChangedListener(new COUINumberPicker.f() { // from class: com.oplus.aiunit.vision.xjo
            @Override // com.coui.appcompat.picker.COUINumberPicker.f
            public final void a(COUINumberPicker cOUINumberPicker2, int i, int i2) {
                ViewDsl.g2(intRef, function12, cOUINumberPicker2, i, i2);
            }
        });
        cOUIAlertDialogBuilder.setView(cOUINumberPicker);
        cOUIAlertDialogBuilder.setPositiveButton(charSequence, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.yjo
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ViewDsl.D4(function13, intRef, dialogInterface, i);
            }
        });
        return Unit.INSTANCE;
    }

    static Unit k5(Function0 function0, Function0 function02, final int i, Function0 function03, CharSequence charSequence, final Function1 function1, final Function1 function12, COUIAlertDialogBuilder cOUIAlertDialogBuilder) {
        Pair pair;
        Pair pair2;
        Intrinsics.checkNotNullParameter(cOUIAlertDialogBuilder, "<this>");
        COUITimeLimitPicker cOUITimeLimitPicker = new COUITimeLimitPicker(cOUIAlertDialogBuilder.getContext());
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
        COUINumberPicker.c cVar = new COUINumberPicker.c() { // from class: com.oplus.aiunit.vision.zjo
            @Override // com.coui.appcompat.picker.COUINumberPicker.c
            public final String a(int i5) {
                return ViewDsl.D7(i, i5);
            }
        };
        cOUITimeLimitPicker.getHourSpinner().setFormatter(new COUINumberPicker.c() { // from class: com.oplus.aiunit.vision.ako
            @Override // com.coui.appcompat.picker.COUINumberPicker.c
            public final String a(int i5) {
                return ViewDsl.R6(i5);
            }
        });
        minuteSpinner.setFormatter(cVar);
        final int i5 = i2 / i;
        final int i6 = i3 / i;
        R3(intRef2, minuteSpinner, i6, intRef, i5, i4, iIntValue);
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = "";
        final COUITimeLimitPicker.i iVar = new COUITimeLimitPicker.i() { // from class: com.oplus.aiunit.vision.bko
            @Override // com.coui.appcompat.picker.COUITimeLimitPicker.i
            public final void a(COUITimeLimitPicker cOUITimeLimitPicker2, int i7, int i8) {
                ViewDsl.g9(i, objectRef, function1, cOUITimeLimitPicker2, i7, i8);
            }
        };
        if (function02 == null && function03 == null) {
            cOUITimeLimitPicker.setOnTimeChangedListener(iVar);
        } else {
            cOUITimeLimitPicker.setOnTimeChangedListener(new COUITimeLimitPicker.i() { // from class: com.oplus.aiunit.vision.cko
                @Override // com.coui.appcompat.picker.COUITimeLimitPicker.i
                public final void a(COUITimeLimitPicker cOUITimeLimitPicker2, int i7, int i8) {
                    ViewDsl.J4(iVar, minuteSpinner, intRef2, i6, intRef, i5, i4, cOUITimeLimitPicker2, i7, i8);
                }
            });
        }
        cOUIAlertDialogBuilder.setView(cOUITimeLimitPicker);
        cOUIAlertDialogBuilder.setPositiveButton(charSequence, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.dko
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i7) {
                ViewDsl.F6(objectRef, function12, dialogInterface, i7);
            }
        });
        return Unit.INSTANCE;
    }

    static /* synthetic */ void l2(ViewDsl viewDsl, Activity activity, String str, String str2, String str3, Function1 function1, int i, Object obj) throws Resources.NotFoundException {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: showCOUIAlertDialog");
        }
        if ((i & 2) != 0) {
            str2 = "";
        }
        String str4 = str2;
        if ((i & 4) != 0) {
            str3 = w0h.j(com.heytap.health.base.R$string.lib_base_share_dialog_cancel);
        }
        String str5 = str3;
        if ((i & 8) != 0) {
            function1 = new Function1() { // from class: com.oplus.aiunit.vision.rko
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ViewDsl.N3((COUIAlertDialogBuilder) obj2);
                }
            };
        }
        viewDsl.showCOUIAlertDialog(activity, str, str4, str5, function1);
    }

    static /* synthetic */ void l7(ViewDsl viewDsl, ViewGroup viewGroup, int i, Function1 function1, int i2, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loading");
        }
        if ((i2 & 1) != 0) {
            i = 1;
        }
        viewDsl.loading(viewGroup, i, function1);
    }

    static /* synthetic */ void o3(ViewDsl viewDsl, View view, int i, int i2, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pading");
        }
        if ((i3 & 1) != 0) {
            i = 0;
        }
        if ((i3 & 2) != 0) {
            i2 = 0;
        }
        viewDsl.pading(view, i, i2);
    }

    static Unit o5(FrameLayout.LayoutParams frameLayoutParam) {
        Intrinsics.checkNotNullParameter(frameLayoutParam, "$this$frameLayoutParam");
        frameLayoutParam.gravity = 81;
        return Unit.INSTANCE;
    }

    static Unit p3(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.INSTANCE;
    }

    static Unit p4(COUICheckBox cOUICheckBox) {
        Intrinsics.checkNotNullParameter(cOUICheckBox, "<this>");
        return Unit.INSTANCE;
    }

    static Unit r8(FrameLayout.LayoutParams layoutParams) {
        Intrinsics.checkNotNullParameter(layoutParams, "<this>");
        return Unit.INSTANCE;
    }

    static Unit s8(COUIButton cOUIButton, String str) {
        cOUIButton.setText(str);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    static /* synthetic */ FrameLayout.LayoutParams w5(ViewDsl viewDsl, View view, int i, int i2, Function1 function1, int i3, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: frameLayoutParam");
        }
        if ((i3 & 1) != 0) {
            i = -1;
        }
        if ((i3 & 2) != 0) {
            i2 = -2;
        }
        if ((i3 & 4) != 0) {
            function1 = new Function1() { // from class: com.oplus.aiunit.vision.eko
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return ViewDsl.r8((FrameLayout.LayoutParams) obj2);
                }
            };
        }
        return viewDsl.frameLayoutParam(view, i, i2, function1);
    }

    static /* synthetic */ void x7(ViewDsl viewDsl, View view, int i, int i2, int i3, int i4, int i5, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: pading");
        }
        if ((i5 & 1) != 0) {
            i = 0;
        }
        if ((i5 & 2) != 0) {
            i2 = 0;
        }
        if ((i5 & 4) != 0) {
            i3 = 0;
        }
        if ((i5 & 8) != 0) {
            i4 = 0;
        }
        viewDsl.pading(view, i, i2, i3, i4);
    }

    static Unit y2(LiveData liveData, LiveData liveData2, LiveData liveData3, ViewDsl viewDsl, Function0 function0, final COUIButton button) {
        Intrinsics.checkNotNullParameter(button, "$this$button");
        Object context = button.getContext();
        if (!(context instanceof LifecycleOwner)) {
            context = null;
        }
        LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
        Intrinsics.checkNotNull(lifecycleOwner);
        if (liveData != null) {
            liveData.observe(lifecycleOwner, new kpp(new Function1() { // from class: com.oplus.aiunit.vision.gko
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ViewDsl.H8(button, (Boolean) obj);
                }
            }));
        }
        if (liveData2 != null) {
            liveData2.observe(lifecycleOwner, new kpp(new Function1() { // from class: com.oplus.aiunit.vision.iko
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return ViewDsl.B4(button, (Boolean) obj);
                }
            }));
        }
        liveData3.observe(lifecycleOwner, new kpp(new Function1() { // from class: com.oplus.aiunit.vision.jko
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewDsl.s8(button, (String) obj);
            }
        }));
        seh.b(button).d(new b(function0));
        w5(viewDsl, button, 0, w0h.b(44.0f), new Function1() { // from class: com.oplus.aiunit.vision.kko
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewDsl.V1((FrameLayout.LayoutParams) obj);
            }
        }, 1, null);
        return Unit.INSTANCE;
    }

    default void active(@NotNull StateListDrawable stateListDrawable, @NotNull Function1<? super GradientDrawable, Unit> config) {
        Intrinsics.checkNotNullParameter(stateListDrawable, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        GradientDrawable gradientDrawable = new GradientDrawable();
        config.invoke(gradientDrawable);
        stateListDrawable.addState(new int[]{R.attr.state_pressed}, gradientDrawable);
        stateListDrawable.addState(new int[]{R.attr.state_selected}, gradientDrawable);
        stateListDrawable.addState(new int[]{R.attr.state_checked}, gradientDrawable);
    }

    default void add(@NotNull LinearLayout linearLayout, @NotNull View view, @NotNull Function1<? super LinearLayout.LayoutParams, Unit> config) {
        Intrinsics.checkNotNullParameter(linearLayout, "<this>");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(config, "config");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        config.invoke(layoutParams);
        linearLayout.addView(view, layoutParams);
    }

    default <T extends ViewGroup> void autoShapeCard(@NotNull T t, int i, int i2, @NotNull Function1<? super LinearLayout, Unit> content) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        Context context = t.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        ItemListAutoShapeCard itemListAutoShapeCard = new ItemListAutoShapeCard(context, null, 2, null);
        content.invoke(itemListAutoShapeCard);
        ViewGroup.LayoutParams layoutParams = itemListAutoShapeCard.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(i, i2);
        }
        t.addView(itemListAutoShapeCard, layoutParams);
    }

    default <T extends View> void background(@NotNull T t, @NotNull Function1<? super GradientDrawable, Unit> config) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        GradientDrawable gradientDrawable = new GradientDrawable();
        config.invoke(gradientDrawable);
        t.setBackground(gradientDrawable);
    }

    default <T extends View> void backgroundSelector(@NotNull T t, @NotNull Function1<? super StateListDrawable, Unit> config) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        StateListDrawable stateListDrawable = new StateListDrawable();
        config.invoke(stateListDrawable);
        t.setBackground(stateListDrawable);
    }

    @SuppressLint({"CheckResult"})
    @NotNull
    default View bottomButton(@NotNull final BaseActivity baseActivity, @NotNull final Function1<? super FrameLayout, Unit> bottomContent) {
        Intrinsics.checkNotNullParameter(baseActivity, "<this>");
        Intrinsics.checkNotNullParameter(bottomContent, "bottomContent");
        return M9(this, (FrameLayout) baseActivity.findViewById(R.id.content), 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.hko
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewDsl.V4(baseActivity, bottomContent, this, (FrameLayout) obj);
            }
        }, 3, null);
    }

    @NotNull
    default <T extends ViewGroup> FrameLayout box(@NotNull T t, int i, int i2, @NotNull Function1<? super FrameLayout, Unit> content) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        FrameLayout frameLayout = new FrameLayout(t.getContext());
        content.invoke(frameLayout);
        ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(i, i2);
        }
        t.addView(frameLayout, layoutParams);
        return frameLayout;
    }

    default <T extends ViewGroup> void button(@NotNull T t, @NotNull Function1<? super COUIButton, Unit> content) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        COUIButton cOUIButton = new COUIButton(t.getContext(), null, R$attr.couiSmallButtonColorStyle);
        content.invoke(cOUIButton);
        y4(t, cOUIButton);
    }

    default <T extends ViewGroup> void canvas(@NotNull T t, int i, int i2, @NotNull Function1<? super a, Unit> drawScope) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.checkNotNullParameter(drawScope, "drawScope");
        Context context = t.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        a aVar = new a();
        drawScope.invoke(aVar);
        t.addView(new CanvasView(context, aVar, null, 0, 12, null), i, i2);
    }

    @NotNull
    default <T extends ViewGroup> COUICheckBox checkBox(@NotNull T t, int i, @NotNull Function1<? super COUICheckBox, Unit> content) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        COUICheckBox cOUICheckBox = new COUICheckBox(t.getContext(), null, R$attr.couiCheckBoxStyle);
        content.invoke(cOUICheckBox);
        ViewGroup.LayoutParams layoutParams = cOUICheckBox.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(i, i);
        }
        t.addView(cOUICheckBox, layoutParams);
        return cOUICheckBox;
    }

    default <T extends ViewGroup> void chip(@NotNull T t, int i, @NotNull Function1<? super COUIChip, Unit> content) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        COUIChip cOUIChip = new COUIChip(t.getContext(), null, com.support.chip.R$attr.couiChipStyle);
        cOUIChip.setLayoutParams(new ViewGroup.LayoutParams(i, i));
        content.invoke(cOUIChip);
        y4(t, cOUIChip);
    }

    default <T extends ViewGroup> void column(@NotNull T t, int i, int i2, @NotNull Function1<? super COUICheckedLinearLayout, Unit> content) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        COUICheckedLinearLayout cOUICheckedLinearLayout = new COUICheckedLinearLayout(t.getContext());
        content.invoke(cOUICheckedLinearLayout);
        cOUICheckedLinearLayout.setOrientation(1);
        ViewGroup.LayoutParams layoutParams = cOUICheckedLinearLayout.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(i, i2);
        }
        t.addView(cOUICheckedLinearLayout, layoutParams);
    }

    @NotNull
    default ConstraintLayout.LayoutParams constraintLayoutParam(@NotNull View view, int i, int i2, @NotNull Function1<? super ConstraintLayout.LayoutParams, Unit> params) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(i, i2);
        params.invoke(layoutParams);
        view.setLayoutParams(layoutParams);
        return layoutParams;
    }

    default void couiImageView(@NotNull ViewGroup viewGroup, @NotNull Function1<? super COUIRoundImageView, Unit> config) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        COUIRoundImageView cOUIRoundImageView = new COUIRoundImageView(viewGroup.getContext());
        config.invoke(cOUIRoundImageView);
        y4(viewGroup, cOUIRoundImageView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    default void d5(Function2<? super CoroutineScope, ? super Continuation<? super Unit>, ? extends Object> block) {
        LifecycleCoroutineScope lifecycleScope;
        if (this instanceof LifecycleOwner) {
            BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope((LifecycleOwner) this), null, null, new ViewDsl$launch$1(this, block, null), 3, null);
            return;
        }
        if (!(this instanceof View)) {
            throw new IllegalStateException("no lifecycleScope");
        }
        Context context = ((View) this).getContext();
        AppCompatActivity appCompatActivity = (AppCompatActivity) (context instanceof AppCompatActivity ? context : null);
        if (appCompatActivity == null || (lifecycleScope = LifecycleOwnerKt.getLifecycleScope(appCompatActivity)) == null) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(lifecycleScope, null, null, block, 3, null);
    }

    /* renamed from: default */
    default void mo4843default(@NotNull StateListDrawable stateListDrawable, @NotNull Function1<? super GradientDrawable, Unit> config) {
        Intrinsics.checkNotNullParameter(stateListDrawable, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        GradientDrawable gradientDrawable = new GradientDrawable();
        config.invoke(gradientDrawable);
        stateListDrawable.addState(new int[0], gradientDrawable);
    }

    default void editTextView(@NotNull ViewGroup viewGroup, @NotNull Function1<? super EditText, Unit> config) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        EditText editText = new EditText(viewGroup.getContext(), null);
        config.invoke(editText);
        y4(viewGroup, editText);
    }

    default int errorColor(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return context.getColor(R$color.coui_preference_warning_title_text_color);
    }

    default <T extends ViewGroup> void floatingButton(@NotNull T t, @NotNull Function1<? super COUIFloatingButton, Unit> content) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        COUIFloatingButton cOUIFloatingButton = new COUIFloatingButton(t.getContext());
        content.invoke(cOUIFloatingButton);
        y4(t, cOUIFloatingButton);
    }

    default void fontFamily(@NotNull TextView textView, @NotNull String family) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        Intrinsics.checkNotNullParameter(family, "family");
        textView.setTypeface(Typeface.create(family, 0));
    }

    default void fontMedium(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setTypeface(Typeface.create(SysFontMode.SYS_OPPO_SANS_MEDIUM, 0));
    }

    default void fontRegular(@NotNull TextView textView) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setTypeface(Typeface.create("sans-serif-regular", 0));
    }

    @NotNull
    default FrameLayout.LayoutParams frameLayoutParam(@NotNull View view, int i, int i2, @NotNull Function1<? super FrameLayout.LayoutParams, Unit> params) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(i, i2);
        params.invoke(layoutParams);
        view.setLayoutParams(layoutParams);
        return layoutParams;
    }

    default <T extends ViewGroup> void horizontalProgressBar(@NotNull T t, int i, int i2, @NotNull Function1<? super COUIHorizontalProgressBar, Unit> content) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        COUIHorizontalProgressBar cOUIHorizontalProgressBar = new COUIHorizontalProgressBar(t.getContext());
        content.invoke(cOUIHorizontalProgressBar);
        ViewGroup.LayoutParams layoutParams = cOUIHorizontalProgressBar.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(i, i2);
        }
        t.addView(cOUIHorizontalProgressBar, layoutParams);
    }

    default void icon(@NotNull ViewGroup viewGroup, @NotNull Function1<? super ImageView, Unit> config) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        ImageView imageView = new ImageView(viewGroup.getContext());
        config.invoke(imageView);
        y4(viewGroup, imageView);
    }

    /* JADX WARN: Multi-variable type inference failed */
    default void indicatorViewPager(@NotNull ViewGroup viewGroup, int i, int i2, @Nullable Function1<? super IndicatorViewPager2, Unit> function1, @NotNull List<JViewBean> defList, @Nullable OnViewClickListener<JViewBean> onViewClickListener) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(defList, "defList");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        IndicatorViewPager2 indicatorViewPager2 = new IndicatorViewPager2(context, null, 2, 0 == true ? 1 : 0);
        indicatorViewPager2.setLayoutParams(new ViewGroup.LayoutParams(i, i2));
        indicatorViewPager2.f(defList);
        if (function1 != null) {
            function1.invoke(indicatorViewPager2);
        }
        y4(viewGroup, indicatorViewPager2);
    }

    default void inputView(@NotNull ViewGroup viewGroup, @NotNull Function1<? super COUIInputView, Unit> config) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        COUIInputView cOUIInputView = new COUIInputView(viewGroup.getContext());
        config.invoke(cOUIInputView);
        y4(viewGroup, cOUIInputView);
    }

    default <T extends ViewGroup> void line(@NotNull T t, @NotNull Function1<? super View, Unit> config) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        View view = new View(t.getContext());
        view.setBackgroundColor(zb2.a(t.getContext(), R$attr.couiColorDivider));
        view.setLayoutParams(new ViewGroup.LayoutParams(-1, w0h.b(0.33f)));
        config.invoke(view);
        y4(t, view);
    }

    @NotNull
    default LinearLayout.LayoutParams linearParam(@NotNull View view, int i, int i2, @NotNull Function1<? super LinearLayout.LayoutParams, Unit> params) {
        Intrinsics.checkNotNullParameter(view, "<this>");
        Intrinsics.checkNotNullParameter(params, "params");
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i, i2);
        params.invoke(layoutParams);
        view.setLayoutParams(layoutParams);
        return layoutParams;
    }

    default <T extends ViewGroup> void linearlayout(@NotNull T t, int i, int i2, float f, @NotNull Function1<? super LinearLayout, Unit> content) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        LinearLayout linearLayout = new LinearLayout(t.getContext());
        content.invoke(linearLayout);
        if (!(t instanceof LinearLayout)) {
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            if (layoutParams == null) {
                layoutParams = new ViewGroup.LayoutParams(i, i2);
            }
            t.addView(linearLayout, layoutParams);
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = linearLayout.getLayoutParams();
        ViewGroup.LayoutParams layoutParams3 = layoutParams2;
        if (layoutParams2 == null) {
            LinearLayout.LayoutParams layoutParams4 = new LinearLayout.LayoutParams(i, i2);
            if (f > 0.0f) {
                layoutParams4.weight = f;
            }
            Unit unit = Unit.INSTANCE;
            layoutParams3 = layoutParams4;
        }
        t.addView(linearLayout, layoutParams3);
    }

    default <T extends ViewGroup> void loading(@NotNull T t, int i, @NotNull Function1<? super COUICompProgressIndicator, Unit> content) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        COUICompProgressIndicator cOUICompProgressIndicator = new COUICompProgressIndicator(t.getContext());
        cOUICompProgressIndicator.setLoadingType(i);
        content.invoke(cOUICompProgressIndicator);
        Unit unit = Unit.INSTANCE;
        y4(t, cOUICompProgressIndicator);
    }

    default <T extends ViewGroup> void lottie(@NotNull T t, @NotNull Function1<? super EffectiveAnimationView, Unit> content) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        EffectiveAnimationView effectiveAnimationView = new EffectiveAnimationView(t.getContext());
        content.invoke(effectiveAnimationView);
        y4(t, effectiveAnimationView);
    }

    @NotNull
    default <X, Y> LiveData<Y> mapChangeNoNull(@NotNull LiveData<X> liveData, @NotNull final Function1<? super X, ? extends Y> transform) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(liveData, new kpp(new Function1() { // from class: com.oplus.aiunit.vision.tko
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewDsl.Y4(transform, mediatorLiveData, obj);
            }
        }));
        return mediatorLiveData;
    }

    default void multiInputView(@NotNull ViewGroup viewGroup, @NotNull Function1<? super COUICardMultiInputView, Unit> config) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        COUICardMultiInputView cOUICardMultiInputView = new COUICardMultiInputView(viewGroup.getContext());
        config.invoke(cOUICardMultiInputView);
        y4(viewGroup, cOUICardMultiInputView);
    }

    default <T extends ViewGroup> void navigation(@NotNull T t, @NotNull Function1<? super COUINavigationView, Unit> content) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        COUINavigationView cOUINavigationView = new COUINavigationView(t.getContext());
        content.invoke(cOUINavigationView);
        y4(t, cOUINavigationView);
    }

    default <T> void observe(@NotNull Flow<? extends T> flow, @NotNull FlowCollector<? super T> collector) {
        Intrinsics.checkNotNullParameter(flow, "<this>");
        Intrinsics.checkNotNullParameter(collector, "collector");
        d5(new ViewDsl$observe$1$1(flow, collector, null));
    }

    @NotNull
    default <R, T> LiveData<R> observerOne(@NotNull LiveData<T> liveData, @NotNull final Function1<? super T, ? extends R> transform) {
        Intrinsics.checkNotNullParameter(liveData, "<this>");
        Intrinsics.checkNotNullParameter(transform, "transform");
        if (liveData.getValue() == null) {
            throw new RuntimeException("LiveData must init data");
        }
        final MediatorLiveData mediatorLiveData = new MediatorLiveData();
        mediatorLiveData.addSource(liveData, new kpp(new Function1() { // from class: com.oplus.aiunit.vision.uko
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewDsl.U5(mediatorLiveData, transform, obj);
            }
        }));
        return mediatorLiveData;
    }

    default <T extends View> void pading(@NotNull T t, int i, int i2) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        t.setPadding(i, i2, i, i2);
    }

    default void preferenceSummaryStyle(@NotNull TextView textView, @Nullable Float f) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setTextAppearance(R$style.COUIPreferenceSummaryStyle);
        if (f != null) {
            textView.setTextSize(f.floatValue());
        }
    }

    default void preferenceTitleStyle(@NotNull TextView textView, @Nullable Float f) {
        Intrinsics.checkNotNullParameter(textView, "<this>");
        textView.setTextAppearance(R$style.COUIPreferenceTitleStyle);
        if (f != null) {
            textView.setTextSize(f.floatValue());
        }
    }

    default void recycleView(@NotNull ViewGroup viewGroup, @NotNull List<? extends JViewBean> defList, @Nullable OnViewClickListener<JViewBean> onViewClickListener, @NotNull Function1<? super COUIRecyclerView, Unit> content) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(defList, "defList");
        Intrinsics.checkNotNullParameter(content, "content");
        COUIRecyclerView cOUIRecyclerView = new COUIRecyclerView(viewGroup.getContext());
        if (onViewClickListener != null) {
            cOUIRecyclerView.setAdapter(new JVBrecvAdapter(defList, onViewClickListener));
        } else if (viewGroup.getContext() instanceof OnViewClickListener) {
            Object context = viewGroup.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type com.heytap.sporthealth.blib.adapter.face.OnViewClickListener<com.heytap.sporthealth.blib.adapter.vb.JViewBean>");
            cOUIRecyclerView.setAdapter(new JVBrecvAdapter(defList, (OnViewClickListener) context));
        } else {
            cOUIRecyclerView.setAdapter(new JVBrecvAdapter(defList));
        }
        cOUIRecyclerView.setLayoutManager(new JLinearLayoutManager(viewGroup.getContext(), 0, false));
        content.invoke(cOUIRecyclerView);
        y4(viewGroup, cOUIRecyclerView);
    }

    default void resultStateView(@NotNull ViewGroup viewGroup, @NotNull Function1<? super COUICompleteStateView, Unit> config) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        Context context = viewGroup.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        COUICompleteStateView cOUICompleteStateView = new COUICompleteStateView(context, null, 0, com.support.component.R$style.COUICompleteStateView);
        config.invoke(cOUICompleteStateView);
        if (cOUICompleteStateView.getLayoutParams() != null) {
            viewGroup.addView(cOUICompleteStateView, cOUICompleteStateView.getLayoutParams());
        } else {
            viewGroup.addView(cOUICompleteStateView, -1, -2);
        }
    }

    @NotNull
    default <T extends ViewGroup> COUIRotateView rotate(@NotNull T t, @NotNull Function1<? super COUIRotateView, Unit> content) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        COUIRotateView cOUIRotateView = new COUIRotateView(t.getContext());
        cOUIRotateView.setImageResource(R$drawable.coui_line_arrow);
        cOUIRotateView.setLayoutParams(new ViewGroup.LayoutParams(w0h.b(16.0f), w0h.b(24.0f)));
        content.invoke(cOUIRotateView);
        y4(t, cOUIRotateView);
        return cOUIRotateView;
    }

    default <T extends ViewGroup> void row(@NotNull T t, int i, int i2, @NotNull Function1<? super COUICheckedLinearLayout, Unit> content) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        COUICheckedLinearLayout cOUICheckedLinearLayout = new COUICheckedLinearLayout(t.getContext());
        content.invoke(cOUICheckedLinearLayout);
        cOUICheckedLinearLayout.setOrientation(0);
        cOUICheckedLinearLayout.setGravity(16);
        ViewGroup.LayoutParams layoutParams = cOUICheckedLinearLayout.getLayoutParams();
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(i, i2);
        }
        t.addView(cOUICheckedLinearLayout, layoutParams);
    }

    default void showCOUIAlertDialog(@NotNull Activity activity, @NotNull String title, @NotNull String message, @NotNull String negative, @NotNull Function1<? super COUIAlertDialogBuilder, Unit> dialogCreater) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(negative, "negative");
        Intrinsics.checkNotNullParameter(dialogCreater, "dialogCreater");
        COUIAlertDialogBuilder negativeButton = new COUIAlertDialogBuilder(activity).setTitle(title).setNegativeButton(negative, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.wjo
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i) {
                ViewDsl.j6(dialogInterface, i);
            }
        });
        if (!TextUtils.isEmpty(message)) {
            negativeButton.setMessage(message);
        }
        Intrinsics.checkNotNull(negativeButton);
        dialogCreater.invoke(negativeButton);
        negativeButton.show();
    }

    default <T extends ViewGroup> void spacer(@NotNull T t, int i, int i2, int i3, @Nullable ViewGroup.LayoutParams layoutParams) {
        View view;
        Intrinsics.checkNotNullParameter(t, "<this>");
        if (i3 == 0) {
            view = new Space(t.getContext());
        } else {
            view = new View(t.getContext());
            view.setBackgroundColor(i3);
        }
        if (layoutParams == null) {
            layoutParams = new ViewGroup.LayoutParams(i, i2);
        }
        t.addView(view, layoutParams);
    }

    default int summaryColor(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return context.getColor(com.support.appcompat.R$color.coui_preference_secondary_text_color);
    }

    @NotNull
    default TextView textView(@NotNull ViewGroup viewGroup, @NotNull Function1<? super TextView, Unit> content) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        TextView textView = new TextView(viewGroup.getContext());
        content.invoke(textView);
        y4(viewGroup, textView);
        return textView;
    }

    default int themeBgColor(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return zb2.a(context, R$attr.couiColorBackgroundWithCard);
    }

    default int themeColor(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        return zb2.a(context, R$attr.couiColorPrimaryTextOnPopup);
    }

    default <T extends ViewGroup> void timeLimitPicker(@NotNull T t, @NotNull Function1<? super COUITimeLimitPicker, Unit> content) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        COUITimeLimitPicker cOUITimeLimitPicker = new COUITimeLimitPicker(t.getContext());
        content.invoke(cOUITimeLimitPicker);
        y4(t, cOUITimeLimitPicker);
    }

    @NotNull
    default Function1<COUIAlertDialogBuilder, Unit> timeLimitPickerCreater(@NotNull final Function0<Pair<Integer, Integer>> currentTime, final int minuteStep, @Nullable final Function0<Pair<Integer, Integer>> coerceAtLeast, @Nullable final Function0<Pair<Integer, Integer>> coerceAtMost, @NotNull final CharSequence positive, @NotNull final Function1<? super String, Unit> onScrollListener, @NotNull final Function1<? super String, Unit> onTimeSelected) {
        Intrinsics.checkNotNullParameter(currentTime, "currentTime");
        Intrinsics.checkNotNullParameter(positive, "positive");
        Intrinsics.checkNotNullParameter(onScrollListener, "onScrollListener");
        Intrinsics.checkNotNullParameter(onTimeSelected, "onTimeSelected");
        return new Function1() { // from class: com.oplus.aiunit.vision.sko
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewDsl.k5(currentTime, coerceAtLeast, minuteStep, coerceAtMost, positive, onScrollListener, onTimeSelected, (COUIAlertDialogBuilder) obj);
            }
        };
    }

    default <T extends ViewGroup> void timePicker(@NotNull T t, @NotNull Function1<? super COUITimePicker, Unit> content) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        COUITimePicker cOUITimePicker = new COUITimePicker(t.getContext());
        content.invoke(cOUITimePicker);
        y4(t, cOUITimePicker);
    }

    @NotNull
    default Pair<Integer, Integer> toHourMinute(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        List listSplit$default = StringsKt.split$default((CharSequence) str, new String[]{":"}, false, 0, 6, (Object) null);
        return TuplesKt.to(Integer.valueOf(Integer.parseInt((String) listSplit$default.get(0))), Integer.valueOf(Integer.parseInt((String) listSplit$default.get(1))));
    }

    @NotNull
    default Function1<COUIAlertDialogBuilder, Unit> valuePickerCreater(@NotNull final Function1<? super COUINumberPicker, Unit> picker, @NotNull final CharSequence positive, @NotNull final Function1<Object, Unit> onScrollListener, @NotNull final Function1<Object, Unit> onValueSelected) {
        Intrinsics.checkNotNullParameter(picker, "picker");
        Intrinsics.checkNotNullParameter(positive, "positive");
        Intrinsics.checkNotNullParameter(onScrollListener, "onScrollListener");
        Intrinsics.checkNotNullParameter(onValueSelected, "onValueSelected");
        return new Function1() { // from class: com.oplus.aiunit.vision.vko
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewDsl.k3(picker, positive, onScrollListener, onValueSelected, (COUIAlertDialogBuilder) obj);
            }
        };
    }

    @NotNull
    default View view(@NotNull ViewGroup viewGroup, int i, int i2, @NotNull Function0<? extends View> supplyer) {
        Intrinsics.checkNotNullParameter(viewGroup, "<this>");
        Intrinsics.checkNotNullParameter(supplyer, "supplyer");
        View viewInvoke = supplyer.invoke();
        if (viewInvoke.getLayoutParams() == null) {
            viewInvoke.setLayoutParams(new ViewGroup.LayoutParams(i, i2));
        }
        y4(viewGroup, viewInvoke);
        return viewInvoke;
    }

    default void y4(ViewGroup viewGroup, View view) {
        if (view.getLayoutParams() != null) {
            viewGroup.addView(view, view.getLayoutParams());
        } else {
            viewGroup.addView(view);
        }
    }

    default <T extends View> void background(@NotNull T t, @NotNull GradientDrawable.Orientation orientation, @ColorInt @NotNull int[] colors, @NotNull Function1<? super GradientDrawable, Unit> config) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(config, "config");
        GradientDrawable gradientDrawable = new GradientDrawable(orientation, colors);
        config.invoke(gradientDrawable);
        t.setBackground(gradientDrawable);
    }

    default <T extends ViewGroup> void button(@NotNull T t, int i, @NotNull Function1<? super COUIButton, Unit> content) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.checkNotNullParameter(content, "content");
        COUIButton cOUIButton = new COUIButton(t.getContext(), null, i);
        content.invoke(cOUIButton);
        y4(t, cOUIButton);
    }

    default <T extends ViewGroup> void canvas(@NotNull T t, @NotNull ViewGroup.LayoutParams layoutParams, @NotNull Function1<? super a, Unit> drawScope) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        Intrinsics.checkNotNullParameter(layoutParams, "layoutParams");
        Intrinsics.checkNotNullParameter(drawScope, "drawScope");
        Context context = t.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        a aVar = new a();
        drawScope.invoke(aVar);
        t.addView(new CanvasView(context, aVar, null, 0, 12, null), layoutParams);
    }

    default <T extends View> void pading(@NotNull T t, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(t, "<this>");
        t.setPadding(i, i2, i3, i4);
    }

    @SuppressLint({"AutoDispose", "CheckResult"})
    default void bottomButton(@NotNull FrameLayout frameLayout, @NotNull final LiveData<String> buttonText, @Nullable final LiveData<Boolean> liveData, @Nullable final LiveData<Boolean> liveData2, @NotNull final Function0<Unit> onClick) {
        Intrinsics.checkNotNullParameter(frameLayout, "<this>");
        Intrinsics.checkNotNullParameter(buttonText, "buttonText");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        M9(this, frameLayout, 0, 0, new Function1() { // from class: com.oplus.aiunit.vision.wko
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ViewDsl.D2(this.i, liveData, liveData2, buttonText, onClick, (FrameLayout) obj);
            }
        }, 3, null);
    }

    default void spacer(@NotNull LinearLayout linearLayout, @NotNull Function1<? super LinearLayout.LayoutParams, Unit> config) {
        Intrinsics.checkNotNullParameter(linearLayout, "<this>");
        Intrinsics.checkNotNullParameter(config, "config");
        Space space = new Space(linearLayout.getContext());
        LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
        config.invoke(layoutParams);
        linearLayout.addView(space, layoutParams);
    }
}
