package com.heytap.sporthealth.blib.behavior;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.camera.video.AudioStats;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.constraintlayout.core.motion.utils.TypedValues;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.core.widget.NestedScrollView;
import androidx.exifinterface.media.ExifInterface;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import androidx.recyclerview.widget.RecyclerView;
import com.coui.appcompat.toolbar.COUIToolbar;
import com.google.android.material.appbar.AppBarLayout;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.databaseengineservice.db.table.datacollection.DataCollection;
import com.heytap.databaseengineservice.db.table.healtharchives.DBHealthReviewPlan;
import com.heytap.health.ui.R$color;
import com.heytap.health.ui.R$dimen;
import com.heytap.health.ui.R$integer;
import com.heytap.sporthealth.blib.behavior.BaseTitleBehavior;
import com.oplus.aiunit.vision.f2b;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.oth;
import com.oplus.aiunit.vision.p3l;
import com.oplus.aiunit.vision.uji;
import com.oplus.aiunit.vision.x3l;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u009d\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0007\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0003\b\u0088\u0001\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0015\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0011\b'\u0018\u0000 à\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003 á\u0001B\u001b\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJG\u0010\u001b\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\b\u0010\u0019\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u0013¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001d\u001a\u00020\tH$¢\u0006\u0004\b\u001d\u0010\u000bJ\u0017\u0010 \u001a\u00020\r2\b\u0010\u001f\u001a\u0004\u0018\u00010\u001e¢\u0006\u0004\b \u0010!J\r\u0010\"\u001a\u00020\t¢\u0006\u0004\b\"\u0010\u000bJ\r\u0010$\u001a\u00020#¢\u0006\u0004\b$\u0010%R\u0014\u0010)\u001a\u00020&8\u0002X\u0082D¢\u0006\u0006\n\u0004\b'\u0010(R\"\u00100\u001a\u00020\u00038\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R$\u00107\u001a\u0004\u0018\u00010\u00138\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b1\u00102\u001a\u0004\b3\u00104\"\u0004\b5\u00106R$\u0010>\u001a\u0004\u0018\u00010\u00158\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b8\u00109\u001a\u0004\b:\u0010;\"\u0004\b<\u0010=R$\u0010\u001f\u001a\u0004\u0018\u00010\u001e8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR$\u0010K\u001a\u0004\u0018\u00010\u00178\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bE\u0010F\u001a\u0004\bG\u0010H\"\u0004\bI\u0010JR$\u0010O\u001a\u0004\u0018\u00010\u00178\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bL\u0010F\u001a\u0004\bM\u0010H\"\u0004\bN\u0010JR$\u0010V\u001a\u0004\u0018\u00010\u00028\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bP\u0010Q\u001a\u0004\bR\u0010S\"\u0004\bT\u0010UR$\u0010]\u001a\u0004\u0018\u00010\u00118\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bW\u0010X\u001a\u0004\bY\u0010Z\"\u0004\b[\u0010\\R$\u0010a\u001a\u0004\u0018\u00010\u00138\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b^\u00102\u001a\u0004\b_\u00104\"\u0004\b`\u00106R\"\u0010f\u001a\u00020#8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bA\u0010b\u001a\u0004\bc\u0010%\"\u0004\bd\u0010eR\"\u0010j\u001a\u00020#8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bg\u0010b\u001a\u0004\bh\u0010%\"\u0004\bi\u0010eR\"\u0010n\u001a\u00020\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bM\u0010c\u001a\u0004\bk\u0010\u000f\"\u0004\bl\u0010mR\"\u0010q\u001a\u00020\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bo\u0010c\u001a\u0004\b*\u0010\u000f\"\u0004\bp\u0010mR\"\u0010u\u001a\u00020\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\br\u0010c\u001a\u0004\bs\u0010\u000f\"\u0004\bt\u0010mR\"\u0010y\u001a\u00020\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bv\u0010c\u001a\u0004\bw\u0010\u000f\"\u0004\bx\u0010mR\"\u0010{\u001a\u00020\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\bG\u0010c\u001a\u0004\br\u0010\u000f\"\u0004\bz\u0010mR\"\u0010~\u001a\u00020\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b|\u0010c\u001a\u0004\bb\u0010\u000f\"\u0004\b}\u0010mR%\u0010\u0082\u0001\u001a\u00020\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0014\n\u0004\b\u007f\u0010c\u001a\u0005\b\u0080\u0001\u0010\u000f\"\u0005\b\u0081\u0001\u0010mR%\u0010\u0084\u0001\u001a\u00020\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0014\n\u0005\b\u0080\u0001\u0010c\u001a\u0004\bo\u0010\u000f\"\u0005\b\u0083\u0001\u0010mR&\u0010\u0088\u0001\u001a\u00020\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b\u0085\u0001\u0010c\u001a\u0005\b\u0086\u0001\u0010\u000f\"\u0005\b\u0087\u0001\u0010mR&\u0010\u008c\u0001\u001a\u00020\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b\u0089\u0001\u0010c\u001a\u0005\b\u008a\u0001\u0010\u000f\"\u0005\b\u008b\u0001\u0010mR&\u0010\u008f\u0001\u001a\u00020\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b\u008d\u0001\u0010c\u001a\u0005\b\u0085\u0001\u0010\u000f\"\u0005\b\u008e\u0001\u0010mR$\u0010\u0091\u0001\u001a\u00020\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0013\n\u0004\bb\u0010c\u001a\u0004\b1\u0010\u000f\"\u0005\b\u0090\u0001\u0010mR%\u0010\u0093\u0001\u001a\u00020\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0014\n\u0005\b\u008a\u0001\u0010c\u001a\u0004\bW\u0010\u000f\"\u0005\b\u0092\u0001\u0010mR%\u0010\u0096\u0001\u001a\u00020\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0014\n\u0005\b\u0094\u0001\u0010c\u001a\u0004\bP\u0010\u000f\"\u0005\b\u0095\u0001\u0010mR%\u0010\u0098\u0001\u001a\u00020\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0014\n\u0004\bc\u0010c\u001a\u0005\b\u0094\u0001\u0010\u000f\"\u0005\b\u0097\u0001\u0010mR%\u0010\u009a\u0001\u001a\u00020\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0014\n\u0004\b$\u0010c\u001a\u0005\b\u0089\u0001\u0010\u000f\"\u0005\b\u0099\u0001\u0010mR%\u0010\u009c\u0001\u001a\u00020\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0014\n\u0004\b\u001b\u0010c\u001a\u0005\b\u008d\u0001\u0010\u000f\"\u0005\b\u009b\u0001\u0010mR%\u0010\u009f\u0001\u001a\u00020\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0014\n\u0005\b\u009d\u0001\u0010c\u001a\u0004\b\u007f\u0010\u000f\"\u0005\b\u009e\u0001\u0010mR%\u0010 \u0001\u001a\u00020\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0014\n\u0005\b\u008e\u0001\u0010c\u001a\u0004\bv\u0010\u000f\"\u0005\b\u009d\u0001\u0010mR%\u0010£\u0001\u001a\u00020\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0014\n\u0005\b¡\u0001\u0010c\u001a\u0004\b|\u0010\u000f\"\u0005\b¢\u0001\u0010mR&\u0010§\u0001\u001a\u00020\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b¤\u0001\u0010c\u001a\u0005\b¥\u0001\u0010\u000f\"\u0005\b¦\u0001\u0010mR%\u0010ª\u0001\u001a\u00020#8\u0004@\u0004X\u0084\u000e¢\u0006\u0014\n\u0005\b¨\u0001\u0010b\u001a\u0004\b^\u0010%\"\u0005\b©\u0001\u0010eR&\u0010®\u0001\u001a\u00020\r8\u0004@\u0004X\u0084\u000e¢\u0006\u0015\n\u0005\b«\u0001\u0010c\u001a\u0005\b¬\u0001\u0010\u000f\"\u0005\b\u00ad\u0001\u0010mR\"\u0010³\u0001\u001a\r °\u0001*\u0005\u0018\u00010¯\u00010¯\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b±\u0001\u0010²\u0001R\u001f\u0010¸\u0001\u001a\u00030´\u00018\u0004X\u0084\u0004¢\u0006\u000f\n\u0006\bµ\u0001\u0010¶\u0001\u001a\u0005\bg\u0010·\u0001R\u001c\u0010¼\u0001\u001a\u0005\u0018\u00010¹\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bº\u0001\u0010»\u0001R\u001c\u0010À\u0001\u001a\u0005\u0018\u00010½\u00018\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b¾\u0001\u0010¿\u0001R \u0010Ä\u0001\u001a\t\u0018\u00010Á\u0001R\u00020\u00008\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\bÂ\u0001\u0010Ã\u0001R+\u0010Ë\u0001\u001a\u0005\u0018\u00010Å\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\bÆ\u0001\u0010Ç\u0001\u001a\u0005\b'\u0010È\u0001\"\u0006\bÉ\u0001\u0010Ê\u0001R\u001f\u0010Ð\u0001\u001a\u00030Ì\u00018\u0004X\u0084\u0004¢\u0006\u000f\n\u0006\bÍ\u0001\u0010Î\u0001\u001a\u0005\bL\u0010Ï\u0001R)\u0010Ö\u0001\u001a\u00030Ñ\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\bÒ\u0001\u0010«\u0001\u001a\u0005\b8\u0010Ó\u0001\"\u0006\bÔ\u0001\u0010Õ\u0001R)\u0010Ù\u0001\u001a\u00030Ñ\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\b×\u0001\u0010«\u0001\u001a\u0005\b?\u0010Ó\u0001\"\u0006\bØ\u0001\u0010Õ\u0001R)\u0010Ü\u0001\u001a\u00030Ñ\u00018\u0004@\u0004X\u0084\u000e¢\u0006\u0017\n\u0006\bÚ\u0001\u0010«\u0001\u001a\u0005\bE\u0010Ó\u0001\"\u0006\bÛ\u0001\u0010Õ\u0001R(\u0010Ý\u0001\u001a\u00020\r2\u0007\u0010Ý\u0001\u001a\u00020\r8F@FX\u0086\u000e¢\u0006\u000e\u001a\u0005\bÞ\u0001\u0010\u000f\"\u0005\bß\u0001\u0010m¨\u0006â\u0001"}, d2 = {"Lcom/heytap/sporthealth/blib/behavior/BaseTitleBehavior;", "Landroidx/coordinatorlayout/widget/CoordinatorLayout$Behavior;", "Lcom/google/android/material/appbar/AppBarLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "S", "()V", "U", "", "K", "()I", "appBarLayout", "Landroid/widget/LinearLayout;", DataCollection.CONTENT, "Landroid/view/View;", "dividerLine", "Lcom/coui/appcompat/toolbar/COUIToolbar;", "tootlbar", "Landroid/widget/TextView;", DBHealthReviewPlan.TITLE, "subTitle", TypedValues.AttributesType.S_TARGET, "M", "(Lcom/google/android/material/appbar/AppBarLayout;Landroid/widget/LinearLayout;Landroid/view/View;Lcom/coui/appcompat/toolbar/COUIToolbar;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/view/View;)V", "N", "Landroid/view/ViewGroup;", "mScrollView", "b", "(Landroid/view/ViewGroup;)I", ExifInterface.GPS_MEASUREMENT_INTERRUPTED, "", "L", "()F", "", CmcdData.OBJECT_TYPE_INIT_SEGMENT, "Ljava/lang/String;", "TAG", "j", "Landroid/content/Context;", "getMContext", "()Landroid/content/Context;", "setMContext", "(Landroid/content/Context;)V", "mContext", "k", "Landroid/view/View;", "d", "()Landroid/view/View;", UserInfo.SEX_OTHER, "(Landroid/view/View;)V", "mChild", CmcdData.STREAM_TYPE_LIVE, "Lcom/coui/appcompat/toolbar/COUIToolbar;", "J", "()Lcom/coui/appcompat/toolbar/COUIToolbar;", "setMToolbar", "(Lcom/coui/appcompat/toolbar/COUIToolbar;)V", "mToolbar", CmcdData.OBJECT_TYPE_MANIFEST, "Landroid/view/ViewGroup;", CmcdData.STREAMING_FORMAT_SS, "()Landroid/view/ViewGroup;", "setMScrollView", "(Landroid/view/ViewGroup;)V", "n", "Landroid/widget/TextView;", "y", "()Landroid/widget/TextView;", "setMTitle", "(Landroid/widget/TextView;)V", "mTitle", "o", "u", "setMSubTitle", "mSubTitle", TtmlNode.TAG_P, "Lcom/google/android/material/appbar/AppBarLayout;", "getMAppBarLayout", "()Lcom/google/android/material/appbar/AppBarLayout;", "setMAppBarLayout", "(Lcom/google/android/material/appbar/AppBarLayout;)V", "mAppBarLayout", "q", "Landroid/widget/LinearLayout;", "e", "()Landroid/widget/LinearLayout;", "setMContent", "(Landroid/widget/LinearLayout;)V", "mContent", "r", "g", "setMDividerLine", "mDividerLine", UserInfo.SEX_FEMALE, "I", "setMTitleMarginTop", "(F)V", "mTitleMarginTop", "t", "getMTitleMarginTopWithSubtitle", "setMTitleMarginTopWithSubtitle", "mTitleMarginTopWithSubtitle", "f", "setMDividerAlphaChangeOffset", "(I)V", "mDividerAlphaChangeOffset", "v", "setMDividerWidthChangeOffset", "mDividerWidthChangeOffset", "w", CmcdData.STREAMING_FORMAT_HLS, "setMDividerLineMargin", "mDividerLineMargin", "x", "getMDividerHeight", "setMDividerHeight", "mDividerHeight", "setMTargetViewInitY", "mTargetViewInitY", "z", "setMTitleInitHeight", "mTitleInitHeight", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "B", "setMTitleFinalHeight", "mTitleFinalHeight", "setMSubTitleHeight", "mSubTitleHeight", "C", "getMSubTitleMarginBottom", "setMSubTitleMarginBottom", "mSubTitleMarginBottom", "D", "G", "setMTitleInitMarginBottom", "mTitleInitMarginBottom", ExifInterface.LONGITUDE_EAST, "R", "mTitleFinalMarginBottom", "setMEditModeMargin", "mEditModeMargin", "setMPrimaryTitleWidthDiff", "mPrimaryTitleWidthDiff", "H", "setMPrimaryTitleInitWidth", "mPrimaryTitleInitWidth", "setMTitleInitTextSize", "mTitleInitTextSize", "setMTitleFinalTextSize", "mTitleFinalTextSize", "setMTitleInitFontVariation", "mTitleInitFontVariation", "Q", "setMTitleFinalFontVariation", "mTitleFinalFontVariation", "mTempLocationY", ExifInterface.LONGITUDE_WEST, "setMTitleColor", "mTitleColor", "X", "getMSubtitleColor", "setMSubtitleColor", "mSubtitleColor", "Y", "setMScrollDistance", "mScrollDistance", "Z", "getMAppBarLayoutHeight", "setMAppBarLayoutHeight", "mAppBarLayoutHeight", "Lcom/oplus/aiunit/vision/x3l;", "kotlin.jvm.PlatformType", "d0", "Lcom/oplus/aiunit/vision/x3l;", "mSpringSystem", "Lcom/oplus/aiunit/vision/p3l;", "e0", "Lcom/oplus/aiunit/vision/p3l;", "()Lcom/oplus/aiunit/vision/p3l;", "mSpring", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "f0", "Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;", "mOnScrollListener", "Landroidx/core/widget/NestedScrollView$OnScrollChangeListener;", "g0", "Landroidx/core/widget/NestedScrollView$OnScrollChangeListener;", "mScrollChangeListener", "Lcom/heytap/sporthealth/blib/behavior/BaseTitleBehavior$b;", "h0", "Lcom/heytap/sporthealth/blib/behavior/BaseTitleBehavior$b;", "mReboundListener", "Landroid/widget/LinearLayout$LayoutParams;", "i0", "Landroid/widget/LinearLayout$LayoutParams;", "()Landroid/widget/LinearLayout$LayoutParams;", "setMDividerParam", "(Landroid/widget/LinearLayout$LayoutParams;)V", "mDividerParam", "", "j0", "[I", "()[I", "mListViewLocation", "", "k0", "()Z", "P", "(Z)V", "mHasSubtitle", "l0", "setMIsEditMode", "mIsEditMode", "m0", "setMIsPortrait", "mIsPortrait", "initY", "c", "setInitY", "n0", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes10.dex */
public abstract class BaseTitleBehavior extends CoordinatorLayout.Behavior<AppBarLayout> {
    public static final int o0 = 8;

    /* renamed from: A, reason: from kotlin metadata */
    public int mTitleFinalHeight;

    /* renamed from: B, reason: from kotlin metadata */
    public int mSubTitleHeight;

    /* renamed from: C, reason: from kotlin metadata */
    public int mSubTitleMarginBottom;

    /* renamed from: D, reason: from kotlin metadata */
    public int mTitleInitMarginBottom;

    /* renamed from: E, reason: from kotlin metadata */
    public int mTitleFinalMarginBottom;

    /* renamed from: F, reason: from kotlin metadata */
    public int mEditModeMargin;

    /* renamed from: G, reason: from kotlin metadata */
    public int mPrimaryTitleWidthDiff;

    /* renamed from: H, reason: from kotlin metadata */
    public int mPrimaryTitleInitWidth;

    /* renamed from: I, reason: from kotlin metadata */
    public int mTitleInitTextSize;

    /* renamed from: L, reason: from kotlin metadata */
    public int mTitleFinalTextSize;

    /* renamed from: M, reason: from kotlin metadata */
    public int mTitleInitFontVariation;

    /* renamed from: Q, reason: from kotlin metadata */
    public int mTitleFinalFontVariation;

    /* renamed from: R, reason: from kotlin metadata */
    public int mTempLocationY;

    /* renamed from: W, reason: from kotlin metadata */
    public int mTitleColor;

    /* renamed from: X, reason: from kotlin metadata */
    public int mSubtitleColor;

    /* renamed from: Y, reason: from kotlin metadata */
    public float mScrollDistance;

    /* renamed from: Z, reason: from kotlin metadata */
    public int mAppBarLayoutHeight;

    /* renamed from: d0, reason: from kotlin metadata */
    public final x3l mSpringSystem;

    /* renamed from: e0, reason: from kotlin metadata */
    @NotNull
    public final p3l mSpring;

    /* renamed from: f0, reason: from kotlin metadata */
    @Nullable
    public RecyclerView.OnScrollListener mOnScrollListener;

    /* renamed from: g0, reason: from kotlin metadata */
    @Nullable
    public NestedScrollView.OnScrollChangeListener mScrollChangeListener;

    /* renamed from: h0, reason: from kotlin metadata */
    @Nullable
    public b mReboundListener;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final String TAG;

    /* renamed from: i0, reason: from kotlin metadata */
    @Nullable
    public LinearLayout.LayoutParams mDividerParam;

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public Context mContext;

    /* renamed from: j0, reason: from kotlin metadata */
    @NotNull
    public final int[] mListViewLocation;

    /* renamed from: k, reason: from kotlin metadata */
    @Nullable
    public View mChild;

    /* renamed from: k0, reason: from kotlin metadata */
    public boolean mHasSubtitle;

    /* renamed from: l, reason: from kotlin metadata */
    @Nullable
    public COUIToolbar mToolbar;

    /* renamed from: l0, reason: from kotlin metadata */
    public boolean mIsEditMode;

    /* renamed from: m, reason: from kotlin metadata */
    @Nullable
    public ViewGroup mScrollView;

    /* renamed from: m0, reason: from kotlin metadata */
    public boolean mIsPortrait;

    /* renamed from: n, reason: from kotlin metadata */
    @Nullable
    public TextView mTitle;

    /* renamed from: o, reason: from kotlin metadata */
    @Nullable
    public TextView mSubTitle;

    /* renamed from: p, reason: from kotlin metadata */
    @Nullable
    public AppBarLayout mAppBarLayout;

    /* renamed from: q, reason: from kotlin metadata */
    @Nullable
    public LinearLayout mContent;

    /* renamed from: r, reason: from kotlin metadata */
    @Nullable
    public View mDividerLine;

    /* renamed from: s, reason: from kotlin metadata */
    public float mTitleMarginTop;

    /* renamed from: t, reason: from kotlin metadata */
    public float mTitleMarginTopWithSubtitle;

    /* renamed from: u, reason: from kotlin metadata */
    public int mDividerAlphaChangeOffset;

    /* renamed from: v, reason: from kotlin metadata */
    public int mDividerWidthChangeOffset;

    /* renamed from: w, reason: from kotlin metadata */
    public int mDividerLineMargin;

    /* renamed from: x, reason: from kotlin metadata */
    public int mDividerHeight;

    /* renamed from: y, reason: from kotlin metadata */
    public int mTargetViewInitY;

    /* renamed from: z, reason: from kotlin metadata */
    public int mTitleInitHeight;

    @Metadata(d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, d2 = {"Lcom/heytap/sporthealth/blib/behavior/BaseTitleBehavior$b;", "Lcom/oplus/aiunit/vision/uji;", "<init>", "(Lcom/heytap/sporthealth/blib/behavior/BaseTitleBehavior;)V", "Lcom/oplus/aiunit/vision/p3l;", "spring", "", "onSpringUpdate", "(Lcom/oplus/aiunit/vision/p3l;)V", "lib_ui_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
    public final class b extends uji {
        public b() {
        }

        @Override // com.oplus.aiunit.vision.u3l
        public void onSpringUpdate(@NotNull p3l spring) {
            Intrinsics.checkNotNullParameter(spring, "spring");
            if (BaseTitleBehavior.this.getMTempLocationY() != ((int) BaseTitleBehavior.this.getMSpring().e())) {
                ViewGroup mScrollView = BaseTitleBehavior.this.getMScrollView();
                if (mScrollView != null) {
                    mScrollView.scrollBy(0, (int) (spring.c() - BaseTitleBehavior.this.getMTempLocationY()));
                }
                ViewGroup mScrollView2 = BaseTitleBehavior.this.getMScrollView();
                if (mScrollView2 != null) {
                    mScrollView2.getPaddingTop();
                }
            } else {
                BaseTitleBehavior.this.getMSpring().k();
            }
            BaseTitleBehavior baseTitleBehavior = BaseTitleBehavior.this;
            baseTitleBehavior.Q((int) baseTitleBehavior.getMSpring().c());
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BaseTitleBehavior(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.TAG = "BaseTitleBehavior";
        x3l x3lVarG = x3l.g();
        this.mSpringSystem = x3lVarG;
        p3l p3lVarC = x3lVarG.c();
        Intrinsics.checkNotNullExpressionValue(p3lVarC, "createSpring(...)");
        this.mSpring = p3lVarC;
        this.mListViewLocation = new int[2];
        this.mIsPortrait = true;
        Resources resources = context.getResources();
        this.mContext = context;
        this.mDividerLineMargin = resources.getDimensionPixelOffset(R$dimen.lib_base_nx_common_margin);
        this.mDividerWidthChangeOffset = resources.getDimensionPixelOffset(R$dimen.lib_base_nx_line_width_range_count_height);
        this.mDividerAlphaChangeOffset = resources.getDimensionPixelOffset(R$dimen.lib_base_nx_line_alpha_range_change_offset);
        this.mDividerHeight = resources.getDimensionPixelOffset(R$dimen.lib_base_nx_divider_height);
        this.mTitleMarginTop = resources.getDimensionPixelOffset(R$dimen.lib_base_nx_toolbar_title_margin_top);
        this.mTitleMarginTopWithSubtitle = resources.getDimensionPixelOffset(R$dimen.lib_base_nx_toolbar_title_with_subtitle_margin_top);
        this.mTitleInitHeight = resources.getDimensionPixelOffset(R$dimen.lib_base_nx_toolbar_title_init_height);
        this.mTitleFinalHeight = resources.getDimensionPixelOffset(R$dimen.lib_base_nx_toolbar_title_final_height);
        this.mSubTitleHeight = resources.getDimensionPixelOffset(R$dimen.lib_base_nx_toolbar_subtitle_height);
        this.mTitleInitMarginBottom = resources.getDimensionPixelOffset(R$dimen.lib_base_nx_toolbar_title_init_margin_bottom);
        this.mSubTitleMarginBottom = resources.getDimensionPixelOffset(R$dimen.lib_base_nx_toolbar_subtitle_final_margin_bottom);
        this.mTitleInitTextSize = resources.getDimensionPixelSize(R$dimen.lib_base_nx_toolbar_title_init_text_size);
        this.mTitleFinalTextSize = resources.getDimensionPixelSize(R$dimen.lib_base_nx_toolbar_title_final_text_size);
        this.mTitleInitFontVariation = resources.getInteger(R$integer.lib_base_nx_toolbar_title_init_font_variation);
        this.mTitleFinalFontVariation = resources.getInteger(R$integer.lib_base_nx_toolbar_title_final_font_variation);
        this.mEditModeMargin = resources.getDimensionPixelOffset(R$dimen.lib_base_nx_toolbar_title_edit_mode_margin);
        this.mPrimaryTitleWidthDiff = resources.getDimensionPixelOffset(R$dimen.lib_base_nx_toolbar_title_width_diff);
        int i = R$color.lib_ui_black;
        this.mTitleColor = resources.getColor(i);
        this.mSubtitleColor = resources.getColor(i);
        this.mAppBarLayoutHeight = resources.getDimensionPixelOffset(R$dimen.lib_base_nx_category_top_padding) + resources.getDimensionPixelOffset(R$dimen.lib_base_nx_appbar_layout_height) + oth.g();
        V();
    }

    public static final void T(BaseTitleBehavior baseTitleBehavior, NestedScrollView v, int i, int i2, int i3, int i4) {
        Intrinsics.checkNotNullParameter(v, "v");
        if (baseTitleBehavior.mIsPortrait) {
            baseTitleBehavior.N();
        }
    }

    /* renamed from: A, reason: from getter */
    public final int getMTitleFinalFontVariation() {
        return this.mTitleFinalFontVariation;
    }

    /* renamed from: B, reason: from getter */
    public final int getMTitleFinalHeight() {
        return this.mTitleFinalHeight;
    }

    /* renamed from: C, reason: from getter */
    public final int getMTitleFinalMarginBottom() {
        return this.mTitleFinalMarginBottom;
    }

    /* renamed from: D, reason: from getter */
    public final int getMTitleFinalTextSize() {
        return this.mTitleFinalTextSize;
    }

    /* renamed from: E, reason: from getter */
    public final int getMTitleInitFontVariation() {
        return this.mTitleInitFontVariation;
    }

    /* renamed from: F, reason: from getter */
    public final int getMTitleInitHeight() {
        return this.mTitleInitHeight;
    }

    /* renamed from: G, reason: from getter */
    public final int getMTitleInitMarginBottom() {
        return this.mTitleInitMarginBottom;
    }

    /* renamed from: H, reason: from getter */
    public final int getMTitleInitTextSize() {
        return this.mTitleInitTextSize;
    }

    /* renamed from: I, reason: from getter */
    public final float getMTitleMarginTop() {
        return this.mTitleMarginTop;
    }

    @Nullable
    /* renamed from: J, reason: from getter */
    public final COUIToolbar getMToolbar() {
        return this.mToolbar;
    }

    public final int K() {
        int i;
        int i2;
        if (this.mHasSubtitle) {
            i = this.mAppBarLayoutHeight + this.mTitleInitHeight + this.mTitleInitMarginBottom + this.mSubTitleHeight;
            i2 = this.mDividerHeight;
        } else {
            i = this.mAppBarLayoutHeight + this.mTitleInitHeight + this.mTitleInitMarginBottom;
            i2 = this.mDividerHeight;
        }
        return i - i2;
    }

    public final float L() {
        int i;
        int i2;
        if (this.mHasSubtitle) {
            i = this.mTitleInitHeight + this.mTitleInitMarginBottom;
            i2 = this.mSubTitleHeight;
        } else {
            i = this.mTitleInitHeight;
            i2 = this.mTitleInitMarginBottom;
        }
        return i + i2;
    }

    public final void M(@NotNull AppBarLayout appBarLayout, @NotNull LinearLayout content, @NotNull View dividerLine, @NotNull COUIToolbar tootlbar, @NotNull TextView title, @Nullable TextView subTitle, @NotNull View target) {
        Intrinsics.checkNotNullParameter(appBarLayout, "appBarLayout");
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(dividerLine, "dividerLine");
        Intrinsics.checkNotNullParameter(tootlbar, "tootlbar");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(target, "target");
        this.mScrollView = target instanceof ViewGroup ? (ViewGroup) target : null;
        if (this.mToolbar == null) {
            this.mAppBarLayout = appBarLayout;
            this.mContent = content;
            this.mScrollDistance = L();
            this.mDividerLine = dividerLine;
            this.mToolbar = tootlbar;
            this.mTitle = title;
            AppBarLayout appBarLayout2 = this.mAppBarLayout;
            if (appBarLayout2 != null) {
                appBarLayout2.measure(View.MeasureSpec.makeMeasureSpec(oth.e(jf8.a()), 1073741824), 0);
            }
            AppBarLayout appBarLayout3 = this.mAppBarLayout;
            this.mPrimaryTitleInitWidth = appBarLayout3 != null ? appBarLayout3.getMeasuredWidth() : 0;
            this.mSubTitle = subTitle;
            if (subTitle != null) {
                this.mHasSubtitle = subTitle.getVisibility() == 0;
            }
            View view = this.mDividerLine;
            Object layoutParams = view != null ? view.getLayoutParams() : null;
            this.mDividerParam = layoutParams instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams : null;
            ViewGroup viewGroup = this.mScrollView;
            if (viewGroup instanceof RecyclerView) {
                U();
            } else if (viewGroup instanceof NestedScrollView) {
                S();
            }
        }
        f2b.c(this.TAG, "initBehavior mPrimaryTitleInitWidth:" + this.mPrimaryTitleInitWidth);
    }

    public abstract void N();

    public final void O(@Nullable View view) {
        this.mChild = view;
    }

    public final void P(boolean z) {
        this.mHasSubtitle = z;
    }

    public final void Q(int i) {
        this.mTempLocationY = i;
    }

    public final void R(int i) {
        this.mTitleFinalMarginBottom = i;
    }

    public final void S() {
        if (this.mScrollChangeListener == null) {
            this.mScrollChangeListener = new NestedScrollView.OnScrollChangeListener() { // from class: com.oplus.aiunit.vision.jf1
                @Override // androidx.core.widget.NestedScrollView.OnScrollChangeListener
                public final void onScrollChange(NestedScrollView nestedScrollView, int i, int i2, int i3, int i4) {
                    BaseTitleBehavior.T(this.a, nestedScrollView, i, i2, i3, i4);
                }
            };
        }
        NestedScrollView.OnScrollChangeListener onScrollChangeListener = this.mScrollChangeListener;
        if (onScrollChangeListener != null) {
            ViewGroup viewGroup = this.mScrollView;
            Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type androidx.core.widget.NestedScrollView");
            ((NestedScrollView) viewGroup).setOnScrollChangeListener(onScrollChangeListener);
        }
        if (this.mReboundListener == null) {
            this.mReboundListener = new b();
        }
        this.mSpring.a(this.mReboundListener);
    }

    public final void U() {
        if (this.mOnScrollListener == null) {
            this.mOnScrollListener = new RecyclerView.OnScrollListener() { // from class: com.heytap.sporthealth.blib.behavior.BaseTitleBehavior$setOnScrollListener$1
                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrollStateChanged(RecyclerView recyclerView, int newState) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    super.onScrollStateChanged(recyclerView, newState);
                    if (newState == 0) {
                        BaseTitleBehavior baseTitleBehavior = this.a;
                        int iB = baseTitleBehavior.b(baseTitleBehavior.getMScrollView());
                        if (!this.a.getMIsPortrait() || iB < 0) {
                            return;
                        }
                        float f = iB;
                        if (f <= this.a.getMScrollDistance()) {
                            if (f / this.a.getMScrollDistance() <= 0.5f) {
                                this.a.Q(0);
                                p3l mSpring = this.a.getMSpring();
                                mSpring.l(AudioStats.AUDIO_AMPLITUDE_NONE);
                                mSpring.n(-iB);
                                return;
                            }
                            this.a.Q(0);
                            p3l mSpring2 = this.a.getMSpring();
                            BaseTitleBehavior baseTitleBehavior2 = this.a;
                            mSpring2.l(AudioStats.AUDIO_AMPLITUDE_NONE);
                            mSpring2.n(baseTitleBehavior2.getMScrollDistance() - iB);
                        }
                    }
                }

                @Override // androidx.recyclerview.widget.RecyclerView.OnScrollListener
                public void onScrolled(RecyclerView recyclerView, int dx, int dy) {
                    Intrinsics.checkNotNullParameter(recyclerView, "recyclerView");
                    super.onScrolled(recyclerView, dx, dy);
                    if (this.a.getMIsPortrait()) {
                        this.a.N();
                    }
                }
            };
        }
        RecyclerView.OnScrollListener onScrollListener = this.mOnScrollListener;
        if (onScrollListener != null) {
            ViewGroup viewGroup = this.mScrollView;
            if (viewGroup instanceof RecyclerView) {
                Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type androidx.recyclerview.widget.RecyclerView");
                ((RecyclerView) viewGroup).addOnScrollListener(onScrollListener);
            }
        }
        if (this.mReboundListener == null) {
            this.mReboundListener = new b();
        }
        this.mSpring.a(this.mReboundListener);
    }

    public final void V() {
        this.mTargetViewInitY = K();
        this.mScrollDistance = L();
        this.mIsPortrait = true;
    }

    public final int b(@Nullable ViewGroup mScrollView) {
        int i;
        if (mScrollView == null || mScrollView.getChildCount() <= 1) {
            return -1;
        }
        if (mScrollView.getChildCount() > 0) {
            int childCount = mScrollView.getChildCount();
            i = 0;
            while (i < childCount) {
                View childAt = mScrollView.getChildAt(i);
                if (childAt != null && childAt.getVisibility() == 0) {
                    break;
                }
                i++;
            }
            i = 0;
        } else {
            i = 0;
        }
        mScrollView.getChildAt(i).getLocationInWindow(this.mListViewLocation);
        int i2 = this.mTargetViewInitY - this.mListViewLocation[1];
        if (i2 < 0) {
            return 0;
        }
        return i2;
    }

    /* renamed from: c, reason: from getter */
    public final int getMTargetViewInitY() {
        return this.mTargetViewInitY;
    }

    @Nullable
    /* renamed from: d, reason: from getter */
    public final View getMChild() {
        return this.mChild;
    }

    @Nullable
    /* renamed from: e, reason: from getter */
    public final LinearLayout getMContent() {
        return this.mContent;
    }

    /* renamed from: f, reason: from getter */
    public final int getMDividerAlphaChangeOffset() {
        return this.mDividerAlphaChangeOffset;
    }

    @Nullable
    /* renamed from: g, reason: from getter */
    public final View getMDividerLine() {
        return this.mDividerLine;
    }

    /* renamed from: h, reason: from getter */
    public final int getMDividerLineMargin() {
        return this.mDividerLineMargin;
    }

    @Nullable
    /* renamed from: i, reason: from getter */
    public final LinearLayout.LayoutParams getMDividerParam() {
        return this.mDividerParam;
    }

    /* renamed from: j, reason: from getter */
    public final int getMDividerWidthChangeOffset() {
        return this.mDividerWidthChangeOffset;
    }

    /* renamed from: k, reason: from getter */
    public final int getMEditModeMargin() {
        return this.mEditModeMargin;
    }

    /* renamed from: l, reason: from getter */
    public final boolean getMHasSubtitle() {
        return this.mHasSubtitle;
    }

    /* renamed from: m, reason: from getter */
    public final boolean getMIsEditMode() {
        return this.mIsEditMode;
    }

    /* renamed from: n, reason: from getter */
    public final boolean getMIsPortrait() {
        return this.mIsPortrait;
    }

    @NotNull
    /* renamed from: o, reason: from getter */
    public final int[] getMListViewLocation() {
        return this.mListViewLocation;
    }

    /* renamed from: p, reason: from getter */
    public final int getMPrimaryTitleInitWidth() {
        return this.mPrimaryTitleInitWidth;
    }

    /* renamed from: q, reason: from getter */
    public final int getMPrimaryTitleWidthDiff() {
        return this.mPrimaryTitleWidthDiff;
    }

    /* renamed from: r, reason: from getter */
    public final float getMScrollDistance() {
        return this.mScrollDistance;
    }

    @Nullable
    /* renamed from: s, reason: from getter */
    public final ViewGroup getMScrollView() {
        return this.mScrollView;
    }

    @NotNull
    /* renamed from: t, reason: from getter */
    public final p3l getMSpring() {
        return this.mSpring;
    }

    @Nullable
    /* renamed from: u, reason: from getter */
    public final TextView getMSubTitle() {
        return this.mSubTitle;
    }

    /* renamed from: v, reason: from getter */
    public final int getMSubTitleHeight() {
        return this.mSubTitleHeight;
    }

    public final int w() {
        return this.mTargetViewInitY;
    }

    /* renamed from: x, reason: from getter */
    public final int getMTempLocationY() {
        return this.mTempLocationY;
    }

    @Nullable
    /* renamed from: y, reason: from getter */
    public final TextView getMTitle() {
        return this.mTitle;
    }

    /* renamed from: z, reason: from getter */
    public final int getMTitleColor() {
        return this.mTitleColor;
    }
}
