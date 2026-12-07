package com.heytap.health.watchface.business.creation.category.template;

import android.R;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import androidx.compose.runtime.internal.StabilityInferred;
import androidx.exifinterface.media.ExifInterface;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.work.Data;
import com.cloud.sdk.cloudstorage.http.HttpHeaders;
import com.coloros.sceneservice.BuildConfig;
import com.coui.appcompat.snackbar.COUISnackBar;
import com.heytap.accessory.utils.XmlReader;
import com.heytap.databaseengine.model.UserInfo;
import com.heytap.health.base.text.GsonUtil;
import com.heytap.health.watch.watchface.R$plurals;
import com.heytap.health.watch.watchface.R$string;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.my.page.main.WatchFaceMyCenterActivity;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.bean.WfDownloadInfoBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.bean.WfStatusBean;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.exception.WfInstallExceptionType;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.manager.Task;
import com.heytap.health.watch.watchface.business.watchfacecenter.bussiness.store.installer.manager.a;
import com.heytap.health.watch.watchface.datamanager.base.BaseWatchFaceBean;
import com.heytap.health.watch.watchface.proto.Proto;
import com.heytap.health.watchface.business.creation.category.template.TemplateEditPresenter;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateExportMode;
import com.heytap.health.watchface.business.creation.category.template.engine.apply.TemplateShareExportHelper;
import com.heytap.health.watchface.business.creation.category.template.install.TemplateInstallConfig;
import com.heytap.health.watchface.business.creation.category.template.install.TemplateInstallRecordParams;
import com.heytap.health.watchface.business.creation.category.template.install.TemplateStickerSnapshotState;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateEditViewModel;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateImageItem;
import com.heytap.health.watchface.business.creation.category.template.preview.TemplateTimeState;
import com.heytap.health.watchface.business.creation.category.template.util.LinkageQuotaDialog;
import com.heytap.health.watchface.utils.BiEventUtil;
import com.oplus.aiunit.vision.ApplyExportResult;
import com.oplus.aiunit.vision.StickerSnapshot;
import com.oplus.aiunit.vision.TemplateEditSessionContext;
import com.oplus.aiunit.vision.TemplateFrameItem;
import com.oplus.aiunit.vision.TemplatePreviewFrame;
import com.oplus.aiunit.vision.TemplateStickerLayer;
import com.oplus.aiunit.vision.TemplateTextState;
import com.oplus.aiunit.vision.TemplateUiState;
import com.oplus.aiunit.vision.TemplateWidgetSlotState;
import com.oplus.aiunit.vision.WidgetSlot;
import com.oplus.aiunit.vision.a04;
import com.oplus.aiunit.vision.br3;
import com.oplus.aiunit.vision.bzm;
import com.oplus.aiunit.vision.cxe;
import com.oplus.aiunit.vision.eb4;
import com.oplus.aiunit.vision.enh;
import com.oplus.aiunit.vision.ep7;
import com.oplus.aiunit.vision.gp9;
import com.oplus.aiunit.vision.h7l;
import com.oplus.aiunit.vision.hnp;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.iop;
import com.oplus.aiunit.vision.jf8;
import com.oplus.aiunit.vision.jzm;
import com.oplus.aiunit.vision.kym;
import com.oplus.aiunit.vision.mqh;
import com.oplus.aiunit.vision.mva;
import com.oplus.aiunit.vision.nto;
import com.oplus.aiunit.vision.nva;
import com.oplus.aiunit.vision.oc0;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.oop;
import com.oplus.aiunit.vision.pz8;
import com.oplus.aiunit.vision.q1n;
import com.oplus.aiunit.vision.qnm;
import com.oplus.aiunit.vision.rpp;
import com.oplus.aiunit.vision.rum;
import com.oplus.aiunit.vision.stm;
import com.oplus.aiunit.vision.tkp;
import com.oplus.aiunit.vision.u51;
import com.oplus.aiunit.vision.ufl;
import com.oplus.aiunit.vision.v4n;
import com.oplus.aiunit.vision.w0h;
import com.oplus.aiunit.vision.wg1;
import com.oplus.aiunit.vision.wum;
import com.oplus.aiunit.vision.xmp;
import java.io.File;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import kotlinx.coroutines.flow.StateFlow;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@StabilityInferred(parameters = 0)
@Metadata(d1 = {"\u0000\u009e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0014\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u0000 \u0091\u00012\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0002\u0092\u0001B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0011\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\b\u001a\u0004\u0018\u00010\u0005H\u0002¢\u0006\u0004\b\b\u0010\u0007J\u0017\u0010\f\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\tH\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u0010\u001a\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0012\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b\u0012\u0010\u0013JQ\u0010\u001e\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\t2\u0006\u0010\u0016\u001a\u00020\t2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010$\u001a\u00020\u000b2\u0006\u0010!\u001a\u00020 2\u0006\u0010#\u001a\u00020\"H\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\u000eH\u0002¢\u0006\u0004\b&\u0010\u0013J2\u0010(\u001a\u0004\u0018\u00010\"2\u0006\u0010!\u001a\u00020'2\u0006\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u001d\u001a\u00020\u0005H\u0082@¢\u0006\u0004\b(\u0010)J0\u0010*\u001a\u00020\u000b2\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u00052\u0006\u0010#\u001a\u00020\"2\u0006\u0010\u000f\u001a\u00020\u000eH\u0082@¢\u0006\u0004\b*\u0010+J\u0017\u0010,\u001a\u00020\u00052\u0006\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\b,\u0010-J\u000f\u0010.\u001a\u00020\u000bH\u0002¢\u0006\u0004\b.\u0010\u0004J\u001f\u00103\u001a\u00020\u000b2\u0006\u00100\u001a\u00020/2\u0006\u00102\u001a\u000201H\u0002¢\u0006\u0004\b3\u00104J\u000f\u00105\u001a\u00020\u000bH\u0002¢\u0006\u0004\b5\u0010\u0004J\u000f\u00106\u001a\u00020\u000bH\u0002¢\u0006\u0004\b6\u0010\u0004J\u000f\u00107\u001a\u00020\u000bH\u0002¢\u0006\u0004\b7\u0010\u0004J9\u0010<\u001a\u00020\u000b2\u0006\u00108\u001a\u00020\u00052\u0006\u0010\u0015\u001a\u00020\t2\u0006\u00109\u001a\u00020\t2\u0010\b\u0002\u0010;\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010:H\u0002¢\u0006\u0004\b<\u0010=J\u0019\u0010>\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b>\u0010?J\u0019\u0010@\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bH\u0002¢\u0006\u0004\b@\u0010?J\u0017\u0010A\u001a\u00020\u000b2\u0006\u0010\u001d\u001a\u00020\u0005H\u0002¢\u0006\u0004\bA\u0010BJ\u000f\u0010C\u001a\u00020\u000bH\u0002¢\u0006\u0004\bC\u0010\u0004J\u000f\u0010D\u001a\u00020\tH\u0002¢\u0006\u0004\bD\u0010EJ;\u0010I\u001a\u00020\u000b2\u0006\u0010F\u001a\u00020\u00052\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010G\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010H\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\bI\u0010JJ!\u0010K\u001a\u0004\u0018\u00010\u00172\u0006\u0010\u0014\u001a\u00020\u00052\u0006\u0010F\u001a\u00020\u0005H\u0002¢\u0006\u0004\bK\u0010LJ/\u0010R\u001a\u00020\u000b2\u0006\u0010M\u001a\u00020/2\u0006\u0010N\u001a\u00020\u00052\u0006\u0010P\u001a\u00020O2\u0006\u0010Q\u001a\u00020\tH\u0002¢\u0006\u0004\bR\u0010SJ\u0019\u0010V\u001a\u00020\u000b2\b\u0010U\u001a\u0004\u0018\u00010TH\u0014¢\u0006\u0004\bV\u0010WJ\u0019\u0010X\u001a\u00020\u000b2\b\u0010U\u001a\u0004\u0018\u00010TH\u0014¢\u0006\u0004\bX\u0010WJ\u0015\u0010[\u001a\u00020\u000b2\u0006\u0010Z\u001a\u00020Y¢\u0006\u0004\b[\u0010\\J\u0015\u0010_\u001a\u00020\u000b2\u0006\u0010^\u001a\u00020]¢\u0006\u0004\b_\u0010`J\u0017\u0010a\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u001d\u001a\u00020\u0005¢\u0006\u0004\ba\u0010-J\u000f\u0010b\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\bb\u0010\u0007J%\u0010e\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010c\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010d\u001a\u00020/¢\u0006\u0004\be\u0010fJ\r\u0010g\u001a\u00020\t¢\u0006\u0004\bg\u0010EJ\u0015\u0010h\u001a\u00020\u000b2\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\bh\u0010\rJ\r\u0010i\u001a\u00020\u000b¢\u0006\u0004\bi\u0010\u0004J\u0015\u0010j\u001a\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\t¢\u0006\u0004\bj\u0010\rJ\u0017\u0010k\u001a\u00020\u000b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\bk\u0010?J\u000f\u0010l\u001a\u00020\u000bH\u0016¢\u0006\u0004\bl\u0010\u0004R\u0018\u0010o\u001a\u0004\u0018\u00010Y8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bm\u0010nR\u0018\u0010s\u001a\u0004\u0018\u00010p8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bq\u0010rR\u0018\u0010v\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bt\u0010uR\u0018\u0010x\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bw\u0010uR\u0016\u0010{\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\by\u0010zR\u0016\u0010}\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b|\u0010zR\u0016\u0010\u007f\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b~\u0010zR\u0018\u0010\u0081\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0080\u0001\u0010zR\u0019\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u00058\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bX\u0010uR\u001a\u0010\u0084\u0001\u001a\u0004\u0018\u00010]8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\bV\u0010\u0083\u0001R\u0018\u0010\u0086\u0001\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0007\n\u0005\b\u0085\u0001\u0010zR\u0019\u0010\u0089\u0001\u001a\u00020/8\u0002@\u0002X\u0082\u000e¢\u0006\b\n\u0006\b\u0087\u0001\u0010\u0088\u0001R\u001f\u0010\u008e\u0001\u001a\r \u008b\u0001*\u0005\u0018\u00010\u008a\u00010\u008a\u00018F¢\u0006\b\u001a\u0006\b\u008c\u0001\u0010\u008d\u0001R\u0015\u0010\u0090\u0001\u001a\u0004\u0018\u00010\u00058F¢\u0006\u0007\u001a\u0005\b\u008f\u0001\u0010\u0007¨\u0006\u0093\u0001"}, d2 = {"Lcom/heytap/health/watchface/business/creation/category/template/TemplateEditPresenter;", "Lcom/oplus/aiunit/vision/wg1;", "Lcom/oplus/aiunit/vision/gp9;", "<init>", "()V", "", "T0", "()Ljava/lang/String;", "U0", "", "value", "", "b1", "(Z)V", "Lcom/oplus/aiunit/vision/x2n;", "state", "M0", "(Lcom/oplus/aiunit/vision/x2n;)V", "z0", "(Lcom/oplus/aiunit/vision/x2n;)Z", "uniqueId", "isOn", "hasChanged", "Lcom/heytap/health/watch/watchface/datamanager/base/BaseWatchFaceBean;", "wfBean", "Landroid/content/Context;", HttpHeaders.CTX, "Lcom/oplus/aiunit/vision/qnm;", "template", "packageName", "L0", "(Ljava/lang/String;ZZLcom/heytap/health/watch/watchface/datamanager/base/BaseWatchFaceBean;Landroid/content/Context;Lcom/oplus/aiunit/vision/qnm;Lcom/oplus/aiunit/vision/x2n;Ljava/lang/String;)V", "Landroid/app/Activity;", "activity", "Lcom/oplus/aiunit/vision/dm0;", "exportResult", "c1", "(Landroid/app/Activity;Lcom/oplus/aiunit/vision/dm0;)V", "y0", "Landroidx/appcompat/app/AppCompatActivity;", "V0", "(Landroidx/appcompat/app/AppCompatActivity;Lcom/oplus/aiunit/vision/qnm;Lcom/oplus/aiunit/vision/x2n;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "A0", "(Ljava/lang/String;Ljava/lang/String;Lcom/oplus/aiunit/vision/dm0;Lcom/oplus/aiunit/vision/x2n;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "W0", "(Ljava/lang/String;)Ljava/lang/String;", "o0", "", "resultCode", "Lcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/bean/WfStatusBean;", "wfStatusBean", "m1", "(ILcom/heytap/health/watch/watchface/business/watchfacecenter/bussiness/store/installer/bean/WfStatusBean;)V", "i1", "e1", "K0", "wfUnique", "markSyncedOnSuccess", "Lkotlin/Function0;", "onSuccess", "Y0", "(Ljava/lang/String;ZZLkotlin/jvm/functions/Function0;)V", "J0", "(Lcom/oplus/aiunit/vision/qnm;)V", "t0", "q0", "(Ljava/lang/String;)V", "N0", "C0", "()Z", "reason", "isCurrent", "wfBeanFound", "E0", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "v0", "(Ljava/lang/String;Ljava/lang/String;)Lcom/heytap/health/watch/watchface/datamanager/base/BaseWatchFaceBean;", "stage", "text", "", "progress", XmlReader.VALUE_ENABLE, "l1", "(ILjava/lang/String;FZ)V", "Landroid/os/Bundle;", "savedInstanceState", "D", "(Landroid/os/Bundle;)V", "C", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateEditViewModel;", "vm", "s0", "(Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateEditViewModel;)V", "Lcom/oplus/aiunit/vision/bsm;", "session", "r0", "(Lcom/oplus/aiunit/vision/bsm;)V", "X0", "S0", "widgetId", "slotIndex", "Q0", "(Ljava/lang/String;I)Ljava/lang/String;", "D0", "a1", "G0", "P0", "u0", "K", "u", "Lcom/heytap/health/watchface/business/creation/category/template/preview/TemplateEditViewModel;", "viewModel", "Lkotlinx/coroutines/Job;", "v", "Lkotlinx/coroutines/Job;", "collectJob", "w", "Ljava/lang/String;", "wfUniqueId", "x", "currentPackageName", "y", "Z", "isTransferring", "z", "isShareOrExportBusy", ExifInterface.GPS_MEASUREMENT_IN_PROGRESS, "isLinkageQuotaSnackBarShowing", "B", "pendingWristFreeScreenOnSync", "observedTemplateId", "Lcom/oplus/aiunit/vision/bsm;", "sessionContext", ExifInterface.LONGITUDE_EAST, "isTemplateSupportWristSwitch", UserInfo.SEX_FEMALE, "I", "maxTaskLimit", "Lcom/oplus/aiunit/vision/ufl;", "kotlin.jvm.PlatformType", "x0", "()Lcom/oplus/aiunit/vision/ufl;", "storeHelper", "w0", "sharePackageName", "G", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "watchface_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nTemplateEditPresenter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TemplateEditPresenter.kt\ncom/heytap/health/watchface/business/creation/category/template/TemplateEditPresenter\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,1193:1\n1#2:1194\n1761#3,3:1195\n774#3:1198\n865#3,2:1199\n1563#3:1201\n1634#3,3:1202\n1761#3,3:1205\n1761#3,3:1208\n1573#3:1211\n1604#3,4:1212\n*S KotlinDebug\n*F\n+ 1 TemplateEditPresenter.kt\ncom/heytap/health/watchface/business/creation/category/template/TemplateEditPresenter\n*L\n298#1:1195,3\n325#1:1198\n325#1:1199,2\n326#1:1201\n326#1:1202,3\n329#1:1205,3\n651#1:1208,3\n755#1:1211\n755#1:1212,4\n*E\n"})
/* loaded from: classes2.dex */
public final class TemplateEditPresenter extends wg1<gp9> {
    public static final int H = 8;

    /* renamed from: A, reason: from kotlin metadata */
    public boolean isLinkageQuotaSnackBarShowing;

    /* renamed from: B, reason: from kotlin metadata */
    public boolean pendingWristFreeScreenOnSync;

    /* renamed from: C, reason: from kotlin metadata */
    @Nullable
    public String observedTemplateId;

    /* renamed from: D, reason: from kotlin metadata */
    @Nullable
    public TemplateEditSessionContext sessionContext;

    /* renamed from: E, reason: from kotlin metadata */
    public boolean isTemplateSupportWristSwitch;

    /* renamed from: F, reason: from kotlin metadata */
    public int maxTaskLimit = 1;

    /* renamed from: u, reason: from kotlin metadata */
    @Nullable
    public TemplateEditViewModel viewModel;

    /* renamed from: v, reason: from kotlin metadata */
    @Nullable
    public Job collectJob;

    /* renamed from: w, reason: from kotlin metadata */
    @Nullable
    public String wfUniqueId;

    /* renamed from: x, reason: from kotlin metadata */
    @Nullable
    public String currentPackageName;

    /* renamed from: y, reason: from kotlin metadata */
    public boolean isTransferring;

    /* renamed from: z, reason: from kotlin metadata */
    public boolean isShareOrExportBusy;

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class b<T> implements a04 {
        public final /* synthetic */ String j;
        public final /* synthetic */ boolean k;
        public final /* synthetic */ boolean l;
        public final /* synthetic */ BaseWatchFaceBean m;
        public final /* synthetic */ Context n;
        public final /* synthetic */ qnm o;
        public final /* synthetic */ TemplateUiState p;
        public final /* synthetic */ String q;

        public b(String str, boolean z, boolean z2, BaseWatchFaceBean baseWatchFaceBean, Context context, qnm qnmVar, TemplateUiState templateUiState, String str2) {
            this.j = str;
            this.k = z;
            this.l = z2;
            this.m = baseWatchFaceBean;
            this.n = context;
            this.o = qnmVar;
            this.p = templateUiState;
            this.q = str2;
        }

        public static final boolean d() {
            return false;
        }

        public static final int e(Integer num) {
            Intrinsics.checkNotNull(num);
            return num.intValue();
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: c, reason: merged with bridge method [inline-methods] */
        public final void accept(final Integer num) {
            hnp.d("TemplateEditPresenter", "onSetCurrent queryLinkageCount count=" + num);
            if (!mva.c(mva.a, true, new Function0() { // from class: com.oplus.aiunit.vision.wrm
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Boolean.valueOf(TemplateEditPresenter.b.d());
                }
            }, new Function0() { // from class: com.oplus.aiunit.vision.xrm
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Integer.valueOf(TemplateEditPresenter.b.e(num));
                }
            }, 0, 8, null)) {
                TemplateEditPresenter.this.L0(this.j, this.k, this.l, this.m, this.n, this.o, this.p, this.q);
            } else {
                hnp.d("TemplateEditPresenter", "onSetCurrent blocked by linkage quota");
                TemplateEditPresenter.this.e1();
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class c<T> implements a04 {
        public static final c<T> i = new c<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable e) {
            Intrinsics.checkNotNullParameter(e, "e");
            hnp.g("TemplateEditPresenter", "onSetCurrent blocked by linkage quota e=" + e);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class d<T> implements a04 {
        public final /* synthetic */ String j;
        public final /* synthetic */ BaseWatchFaceBean k;
        public final /* synthetic */ Context l;

        public d(String str, BaseWatchFaceBean baseWatchFaceBean, Context context) {
            this.j = str;
            this.k = baseWatchFaceBean;
            this.l = context;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Boolean it) {
            Intrinsics.checkNotNullParameter(it, "it");
            oop.b(TemplateEditPresenter.this.q, this.j, this.k.getCurrentStyleIndex());
            h7l.a(-1, 4);
            cxe.e().h();
            TemplateEditPresenter templateEditPresenter = TemplateEditPresenter.this;
            String string = this.l.getString(R$string.watch_face_install_had_apply);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            templateEditPresenter.l1(0, string, 0.0f, false);
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class e<T> implements a04 {
        public static final e<T> i = new e<>();

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            hnp.g("TemplateEditPresenter", "sendSetCurrentAndStyleMsg failed: " + error.getMessage());
            iin.e(WfInstallExceptionType.getTips(WfInstallExceptionType.EXCEPTION_UNKNOWN));
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class f<T> implements a04 {
        public final /* synthetic */ boolean i;
        public final /* synthetic */ TemplateEditPresenter j;
        public final /* synthetic */ String k;
        public final /* synthetic */ Function0<Unit> l;

        public f(boolean z, TemplateEditPresenter templateEditPresenter, String str, Function0<Unit> function0) {
            this.i = z;
            this.j = templateEditPresenter;
            this.k = str;
            this.l = function0;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Boolean it) {
            TemplateEditViewModel templateEditViewModel;
            Intrinsics.checkNotNullParameter(it, "it");
            if (this.i && (templateEditViewModel = this.j.viewModel) != null) {
                templateEditViewModel.m1();
            }
            hnp.d("TemplateEditPresenter", "presenter send sync success wfUnique=" + this.k);
            Function0<Unit> function0 = this.l;
            if (function0 != null) {
                function0.invoke();
            }
        }
    }

    @Metadata(k = 3, mv = {2, 2, 0}, xi = 48)
    public static final class g<T> implements a04 {
        public final /* synthetic */ String j;

        public g(String str) {
            this.j = str;
        }

        @Override // com.oplus.aiunit.vision.a04
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final void accept(Throwable error) {
            Intrinsics.checkNotNullParameter(error, "error");
            TemplateEditViewModel templateEditViewModel = TemplateEditPresenter.this.viewModel;
            if (templateEditViewModel != null) {
                templateEditViewModel.S1();
            }
            hnp.g("TemplateEditPresenter", "presenter send sync fail wfUnique=" + this.j + " err=" + error.getMessage());
            TemplateEditPresenter.this.N0();
        }
    }

    public static final void B0(TemplateEditPresenter templateEditPresenter, int i, WfStatusBean wfStatusBean) {
        if (i == WfInstallExceptionType.EXCEPTION_INSTALL_STACK_MAX_LIMIT.getValue()) {
            Intrinsics.checkNotNull(wfStatusBean);
            templateEditPresenter.m1(i, wfStatusBean);
        }
    }

    public static /* synthetic */ void F0(TemplateEditPresenter templateEditPresenter, String str, Boolean bool, Boolean bool2, Boolean bool3, int i, Object obj) {
        if ((i & 2) != 0) {
            bool = null;
        }
        if ((i & 4) != 0) {
            bool2 = null;
        }
        if ((i & 8) != 0) {
            bool3 = null;
        }
        templateEditPresenter.E0(str, bool, bool2, bool3);
    }

    public static final Unit H0(TemplateEditPresenter templateEditPresenter, Context context) {
        String string = context.getString(R$string.watch_face_install_had_apply);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        templateEditPresenter.l1(0, string, 0.0f, false);
        return Unit.INSTANCE;
    }

    public static final Integer I0(TemplateEditPresenter templateEditPresenter) {
        int iY = eb4.a().y(templateEditPresenter.getDeviceMac());
        a aVar = a.a;
        String deviceMac = templateEditPresenter.getDeviceMac();
        Intrinsics.checkNotNullExpressionValue(deviceMac, "getDeviceMac(...)");
        return Integer.valueOf(iY + aVar.p(deviceMac));
    }

    public static final Unit O0(TemplateEditPresenter templateEditPresenter, String str, boolean z) {
        StateFlow<Boolean> stateFlowW0;
        StateFlow<Boolean> stateFlowV0;
        templateEditPresenter.b1(z);
        if (z) {
            String string = jf8.a().getString(R$string.watch_face_store_install_waiting);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            templateEditPresenter.l1(1, string, 0.0f, false);
        } else {
            BaseWatchFaceBean baseWatchFaceBeanV0 = templateEditPresenter.v0(str, "refreshCurrentProcessView");
            boolean z2 = baseWatchFaceBeanV0 != null && baseWatchFaceBeanV0.isCurrent();
            TemplateEditViewModel templateEditViewModel = templateEditPresenter.viewModel;
            boolean z3 = (templateEditViewModel == null || (stateFlowV0 = templateEditViewModel.V0()) == null || !stateFlowV0.getValue().booleanValue()) ? false : true;
            TemplateEditViewModel templateEditViewModel2 = templateEditPresenter.viewModel;
            boolean z4 = (templateEditViewModel2 == null || (stateFlowW0 = templateEditViewModel2.W0()) == null || !stateFlowW0.getValue().booleanValue()) ? false : true;
            if (z3) {
                templateEditPresenter.E0("refresh branch=changedApply", Boolean.valueOf(z3), Boolean.valueOf(z2), Boolean.valueOf(baseWatchFaceBeanV0 != null));
                hnp.d("TemplateEditPresenter", "refresh enable=true reason=hasChanged screenOnDirty=" + z4);
                String string2 = jf8.a().getString(R$string.watch_face_install_apply);
                Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                templateEditPresenter.l1(0, string2, 0.0f, true);
                return Unit.INSTANCE;
            }
            if (!z3 && z2) {
                templateEditPresenter.E0("refresh branch=hadApply", Boolean.valueOf(z3), Boolean.valueOf(z2), Boolean.valueOf(baseWatchFaceBeanV0 != null));
                String string3 = jf8.a().getString(R$string.watch_face_install_had_apply);
                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                templateEditPresenter.l1(0, string3, 0.0f, false);
                return Unit.INSTANCE;
            }
            if (templateEditPresenter.C0()) {
                templateEditPresenter.E0("refresh branch=reEditApply hasChanged=" + z3 + " isCurrent=" + z2, Boolean.valueOf(z3), Boolean.valueOf(z2), Boolean.valueOf(baseWatchFaceBeanV0 != null));
                String string4 = jf8.a().getString(R$string.watch_face_install_apply);
                Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
                templateEditPresenter.l1(0, string4, 0.0f, true);
                return Unit.INSTANCE;
            }
            String str2 = z2 ? "newEditHadApply" : "newEditSetCurrent";
            boolean z5 = !z2;
            templateEditPresenter.E0("refresh branch=" + str2, Boolean.valueOf(z3), Boolean.valueOf(z2), Boolean.valueOf(baseWatchFaceBeanV0 != null));
            hnp.d("TemplateEditPresenter", "refresh branch=" + str2 + " enable=" + z5 + " screenOnDirty=" + z4);
            String string5 = z2 ? jf8.a().getString(R$string.watch_face_install_had_apply) : jf8.a().getString(R$string.watch_face_set_it_as_cur_watch_face);
            Intrinsics.checkNotNull(string5);
            templateEditPresenter.l1(0, string5, 0.0f, z5);
        }
        return Unit.INSTANCE;
    }

    public static /* synthetic */ String R0(TemplateEditPresenter templateEditPresenter, String str, int i, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = null;
        }
        if ((i2 & 2) != 0) {
            i = 0;
        }
        return templateEditPresenter.Q0(str, i);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void Z0(TemplateEditPresenter templateEditPresenter, String str, boolean z, boolean z2, Function0 function0, int i, Object obj) {
        if ((i & 8) != 0) {
            function0 = null;
        }
        templateEditPresenter.Y0(str, z, z2, function0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void b1(boolean value) {
        this.isTransferring = value;
        TemplateEditViewModel templateEditViewModel = this.viewModel;
        if (templateEditViewModel != null) {
            templateEditViewModel.F2(value);
        }
    }

    public static final void d1(Activity activity, int i) {
        iin.e(activity.getResources().getQuantityString(R$plurals.watch_face_template_install_cost_tips_format, i, Integer.valueOf(i)));
    }

    public static final void f1(final TemplateEditPresenter templateEditPresenter, Activity activity, Context context) {
        if (templateEditPresenter.isLinkageQuotaSnackBarShowing) {
            return;
        }
        templateEditPresenter.isLinkageQuotaSnackBarShowing = true;
        View viewFindViewById = activity.findViewById(R.id.content);
        BiEventUtil.INSTANCE.o();
        final COUISnackBar cOUISnackBarW = COUISnackBar.w(viewFindViewById, context.getString(R$string.watch_face_linkage_quota_snackbar_message), 5000);
        Intrinsics.checkNotNullExpressionValue(cOUISnackBarW, "make(...)");
        cOUISnackBarW.y(context.getString(R$string.watch_face_linkage_quota_snackbar_action), new View.OnClickListener() { // from class: com.oplus.aiunit.vision.trm
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TemplateEditPresenter.g1(this.i, cOUISnackBarW, view);
            }
        });
        cOUISnackBarW.z();
        viewFindViewById.postDelayed(new Runnable() { // from class: com.oplus.aiunit.vision.urm
            @Override // java.lang.Runnable
            public final void run() {
                TemplateEditPresenter.h1(this.i);
            }
        }, 5000L);
    }

    public static final void g1(TemplateEditPresenter templateEditPresenter, COUISnackBar cOUISnackBar, View view) {
        templateEditPresenter.isLinkageQuotaSnackBarShowing = false;
        BiEventUtil.INSTANCE.m();
        templateEditPresenter.K0();
        cOUISnackBar.j();
    }

    public static final void h1(TemplateEditPresenter templateEditPresenter) {
        templateEditPresenter.isLinkageQuotaSnackBarShowing = false;
    }

    public static final void j1(Activity activity, Context context, final TemplateEditPresenter templateEditPresenter) {
        final COUISnackBar cOUISnackBarW = COUISnackBar.w(activity.findViewById(R.id.content), context.getString(R$string.watch_face_template_apply_finish_tips), 7000);
        Intrinsics.checkNotNullExpressionValue(cOUISnackBarW, "make(...)");
        cOUISnackBarW.y(context.getString(R$string.watch_face_template_apply_finish_action), new View.OnClickListener() { // from class: com.oplus.aiunit.vision.mrm
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                TemplateEditPresenter.k1(this.i, cOUISnackBarW, view);
            }
        });
        cOUISnackBarW.z();
    }

    public static final void k1(TemplateEditPresenter templateEditPresenter, COUISnackBar cOUISnackBar, View view) {
        WatchFaceMyCenterActivity.ib(templateEditPresenter.i(), templateEditPresenter.getDeviceMac());
        cOUISnackBar.j();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void l1(int stage, String text, float progress, boolean enable) {
        Context contextI = i();
        TemplateEditActivity templateEditActivity = contextI instanceof TemplateEditActivity ? (TemplateEditActivity) contextI : null;
        if (templateEditActivity != null) {
            templateEditActivity.Zd(stage, text, progress, enable);
        }
    }

    private final void o0() {
        a.a.i(this, new xmp.c() { // from class: com.oplus.aiunit.vision.prm
            @Override // com.oplus.aiunit.vision.xmp.c
            public final void a(int i, WfStatusBean wfStatusBean) {
                TemplateEditPresenter.p0(this.i, i, wfStatusBean);
            }
        });
    }

    public static final void p0(TemplateEditPresenter templateEditPresenter, int i, WfStatusBean wfStatusBean) {
        String str = templateEditPresenter.wfUniqueId;
        if (str == null || wfStatusBean == null || !Intrinsics.areEqual(wfStatusBean.getUniqueId(), str)) {
            return;
        }
        templateEditPresenter.m1(i, wfStatusBean);
    }

    public final Object A0(String str, String str2, ApplyExportResult applyExportResult, TemplateUiState templateUiState, Continuation<? super Unit> continuation) {
        String str3;
        String str4;
        TemplateTimeState templateTimeState;
        TemplateEditViewModel templateEditViewModel;
        StateFlow<Boolean> stateFlowV0;
        String strX0 = X0(str2);
        List<TemplateImageItem> listE = wum.a.e(applyExportResult.b(), strX0);
        String strW0 = W0(str2);
        if (!new File(strW0).exists()) {
            strW0 = null;
        }
        if (strW0 == null) {
            TemplateImageItem templateImageItem = (TemplateImageItem) CollectionsKt.firstOrNull((List) templateUiState.getImage().b());
            strW0 = templateImageItem != null ? templateImageItem.getFgPath() : null;
            if (strW0 == null) {
                strW0 = "";
            }
        }
        String str5 = strW0;
        WfDownloadInfoBean wfDownloadInfoBean = new WfDownloadInfoBean(str, BuildConfig.VERSION_NAME, applyExportResult.getOutResPath(), 0, (int) RangesKt.coerceIn(ep7.k(applyExportResult.getOutResPath()), 0L, 2147483647L));
        wfDownloadInfoBean.setPreviewUrl(str5);
        wfDownloadInfoBean.setPayStatus(2);
        wfDownloadInfoBean.setWatchKey(this.q.h().getSecretKey());
        String strE = this.q.n().E();
        v4n v4nVar = v4n.a;
        wfDownloadInfoBean.setWfName(v4nVar.g(str2, v4nVar.c(strE, str2)));
        wfDownloadInfoBean.setLocalModified(C0() || !((templateEditViewModel = this.viewModel) == null || (stateFlowV0 = templateEditViewModel.V0()) == null || !stateFlowV0.getValue().booleanValue()));
        wfDownloadInfoBean.setScreenInfo(new WfDownloadInfoBean.a(s().getScreenWidth(), s().getScreenHeight()));
        wfDownloadInfoBean.setLocalCreationV2(true);
        wfDownloadInfoBean.setCreationType(12);
        wfDownloadInfoBean.setPackageName(str2);
        TemplateEditSessionContext templateEditSessionContext = this.sessionContext;
        if (templateEditSessionContext != null && templateEditSessionContext.getFromNfcTouch()) {
            wfDownloadInfoBean.setSource(1);
        }
        F0(this, "installWf isLocalModified=" + wfDownloadInfoBean.isLocalModified() + " res=" + applyExportResult.getOutResPath(), null, null, null, 14, null);
        TemplateEditSessionContext templateEditSessionContext2 = this.sessionContext;
        String outResPath = applyExportResult.getOutResPath();
        String templateId = templateUiState.getTemplateId();
        String configFileName = templateEditSessionContext2 != null ? templateEditSessionContext2.getConfigFileName() : null;
        String dataSourceCategoryId = templateUiState.getDataSourceCategoryId();
        String selectedTextSlotId = templateUiState.getSelectedTextSlotId();
        TemplateTimeState templateTimeStateF = templateUiState.getTimeRender().f();
        List<TemplateTextState> listO = templateUiState.o();
        List<TemplateWidgetSlotState> listB = templateUiState.getWidget().b();
        TemplateFrameItem selectedItem = templateUiState.getFrame().getSelectedItem();
        String id = selectedItem != null ? selectedItem.getId() : null;
        TemplateStickerLayer sticker = templateUiState.getSticker();
        List<StickerSnapshot> listB2 = sticker != null ? sticker.b() : null;
        if (listB2 == null) {
            listB2 = CollectionsKt.emptyList();
        }
        List<StickerSnapshot> list = listB2;
        ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt.throwIndexOverflow();
            }
            StickerSnapshot stickerSnapshot = (StickerSnapshot) obj;
            String id2 = stickerSnapshot.getId();
            String strF = wum.a.f(stickerSnapshot.getPath(), strX0);
            if (strF != null) {
                str3 = templateId;
                str4 = configFileName;
                templateTimeState = templateTimeStateF;
                if (StringsKt.contains$default((CharSequence) strF, (CharSequence) "://", false, 2, (Object) null)) {
                    strF = null;
                }
                if (strF == null) {
                }
                arrayList.add(new TemplateStickerSnapshotState(id2, strF, stickerSnapshot.getScale(), stickerSnapshot.getRotation(), stickerSnapshot.getCenterX(), stickerSnapshot.getCenterY()));
                templateId = str3;
                configFileName = str4;
                templateTimeStateF = templateTimeState;
                i = i2;
            } else {
                str3 = templateId;
                str4 = configFileName;
                templateTimeState = templateTimeStateF;
            }
            strF = q1n.a.p(i);
            arrayList.add(new TemplateStickerSnapshotState(id2, strF, stickerSnapshot.getScale(), stickerSnapshot.getRotation(), stickerSnapshot.getCenterX(), stickerSnapshot.getCenterY()));
            templateId = str3;
            configFileName = str4;
            templateTimeStateF = templateTimeState;
            i = i2;
        }
        String strE2 = GsonUtil.e(new TemplateInstallConfig(templateId, configFileName, str2, dataSourceCategoryId, selectedTextSlotId, listE, templateTimeStateF, listO, listB, id, arrayList, false, templateUiState.getTextColorStyleCurrent(), templateUiState.getTimeColorStyleCurrent(), 2048, null));
        Intrinsics.checkNotNullExpressionValue(strE2, "toJson(...)");
        TemplateInstallRecordParams templateInstallRecordParams = new TemplateInstallRecordParams(str2, outResPath, str5, strE2, 12, nva.a.e(templateUiState.getTemplate()));
        a aVar = a.a;
        String deviceMac = getDeviceMac();
        Intrinsics.checkNotNullExpressionValue(deviceMac, "getDeviceMac(...)");
        rum rumVar = new rum(templateInstallRecordParams);
        List<BaseWatchFaceBean> listK = this.q.k();
        Intrinsics.checkNotNullExpressionValue(listK, "getFavorites(...)");
        aVar.k(new Task(str, deviceMac, wfDownloadInfoBean, rumVar, listK), new xmp.c() { // from class: com.oplus.aiunit.vision.rrm
            @Override // com.oplus.aiunit.vision.xmp.c
            public final void a(int i3, WfStatusBean wfStatusBean) {
                TemplateEditPresenter.B0(this.i, i3, wfStatusBean);
            }
        });
        return Unit.INSTANCE;
    }

    @Override // com.oplus.aiunit.vision.wg1
    public void C(@Nullable Bundle savedInstanceState) {
        o0();
        Proto.DeviceInfo deviceInfo = this.l;
        if (deviceInfo != null) {
            this.isTemplateSupportWristSwitch = tkp.a(deviceInfo.getDeviceMac()).Y2();
            this.maxTaskLimit = tkp.a(deviceInfo.getDeviceMac()).d1();
        }
    }

    public final boolean C0() {
        TemplateEditSessionContext templateEditSessionContext = this.sessionContext;
        return templateEditSessionContext != null && templateEditSessionContext.j();
    }

    @Override // com.oplus.aiunit.vision.wg1
    public void D(@Nullable Bundle savedInstanceState) {
        super.D(savedInstanceState);
    }

    /* renamed from: D0, reason: from getter */
    public final boolean getIsTransferring() {
        return this.isTransferring;
    }

    public final void E0(String reason, Boolean hasChanged, Boolean isCurrent, Boolean wfBeanFound) {
        boolean zBooleanValue;
        StateFlow<Boolean> stateFlowV0;
        String str = C0() ? "REEDIT" : "NEW";
        boolean zBooleanValue2 = false;
        if (hasChanged != null) {
            zBooleanValue = hasChanged.booleanValue();
        } else {
            TemplateEditViewModel templateEditViewModel = this.viewModel;
            zBooleanValue = (templateEditViewModel == null || (stateFlowV0 = templateEditViewModel.V0()) == null || !stateFlowV0.getValue().booleanValue()) ? false : true;
        }
        String str2 = this.wfUniqueId;
        if (str2 == null) {
            str2 = "";
        }
        String str3 = !StringsKt.isBlank(str2) ? str2 : null;
        BaseWatchFaceBean baseWatchFaceBeanV0 = str3 != null ? v0(str3, "logApplyButtonContext") : null;
        boolean zBooleanValue3 = isCurrent != null ? isCurrent.booleanValue() : baseWatchFaceBeanV0 != null && baseWatchFaceBeanV0.isCurrent();
        if (wfBeanFound != null) {
            zBooleanValue2 = wfBeanFound.booleanValue();
        } else if (baseWatchFaceBeanV0 != null) {
            zBooleanValue2 = true;
        }
        hnp.d("TemplateEditPresenter", "applyButton mode=" + str + " pkg=" + this.currentPackageName + " uid=" + str2 + " hasChanged=" + zBooleanValue + " isCurrent=" + zBooleanValue3 + " wfBean=" + zBooleanValue2 + " " + reason);
    }

    public final void G0() {
        String str;
        TemplateEditViewModel templateEditViewModel = this.viewModel;
        if (templateEditViewModel == null) {
            hnp.g("TemplateEditPresenter", "viewModel == null");
            iin.e(w0h.j(R$string.watch_face_store_install_install_failed_error_tips));
            return;
        }
        qnm qnmVarC1 = templateEditViewModel.c1();
        TemplateUiState value = templateEditViewModel.g1().getValue();
        final Context contextI = i();
        if (contextI == null) {
            return;
        }
        if (qnmVarC1 == null) {
            hnp.g("TemplateEditPresenter", "template == null");
            iin.e(contextI.getString(R$string.watch_face_store_install_install_failed_error_tips));
            return;
        }
        if (!y0(value)) {
            iin.e(contextI.getString(R$string.watch_face_template_media_require_one));
            return;
        }
        br3 br3Var = br3.a;
        String deviceMac = getDeviceMac();
        Intrinsics.checkNotNullExpressionValue(deviceMac, "getDeviceMac(...)");
        if (!br3Var.c(contextI, deviceMac)) {
            hnp.g("TemplateEditPresenter", "onSetCurrent condition check failed.");
            return;
        }
        t0(qnmVarC1);
        String str2 = this.wfUniqueId;
        if (str2 == null || (str = this.currentPackageName) == null) {
            return;
        }
        BaseWatchFaceBean baseWatchFaceBeanV0 = v0(str2, "onSetCurrent");
        boolean zBooleanValue = templateEditViewModel.V0().getValue().booleanValue();
        boolean zBooleanValue2 = templateEditViewModel.W0().getValue().booleanValue();
        boolean zBooleanValue3 = templateEditViewModel.h1().getValue().booleanValue();
        if (!zBooleanValue && zBooleanValue2 && baseWatchFaceBeanV0 != null) {
            hnp.d("TemplateEditPresenter", "onSetCurrent path=screenOnOnly wfUniqueId=" + str2 + " isOn=" + zBooleanValue3);
            F0(this, "onSetCurrent path=screenOnOnly", null, null, Boolean.TRUE, 6, null);
            Y0(str2, zBooleanValue3, true, new Function0() { // from class: com.oplus.aiunit.vision.lrm
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return TemplateEditPresenter.H0(this.i, contextI);
                }
            });
            return;
        }
        if (zBooleanValue || baseWatchFaceBeanV0 == null) {
            if (nva.a.e(qnmVarC1) && baseWatchFaceBeanV0 == null) {
                Intrinsics.checkNotNullExpressionValue(ocd.W(new Callable() { // from class: com.oplus.aiunit.vision.nrm
                    @Override // java.util.concurrent.Callable
                    public final Object call() {
                        return TemplateEditPresenter.I0(this.i);
                    }
                }).D0(pz8.a()).h0(oc0.b()).b(new b(str2, zBooleanValue3, zBooleanValue, baseWatchFaceBeanV0, contextI, qnmVarC1, value, str), c.i), "subscribe(...)");
                return;
            } else {
                L0(str2, zBooleanValue3, zBooleanValue, baseWatchFaceBeanV0, contextI, qnmVarC1, value, str);
                return;
            }
        }
        hnp.d("TemplateEditPresenter", "onSetCurrent path=setCurrentOnly wfUniqueId=" + str2 + " screenOnDirty=" + zBooleanValue2);
        F0(this, "onSetCurrent path=setCurrentOnly", null, null, null, 14, null);
        Intrinsics.checkNotNullExpressionValue(iop.y(str2, str, BuildConfig.VERSION_NAME, baseWatchFaceBeanV0.getCurrentStyleIndex(), null, this.q.h().getSecretKey(), 2).D0(mqh.d()).h0(oc0.b()).b(new d(str2, baseWatchFaceBeanV0, contextI), e.i), "subscribe(...)");
    }

    public final void J0(qnm template) {
        String strJ;
        if (template == null || (strJ = template.j()) == null || Intrinsics.areEqual(strJ, this.observedTemplateId)) {
            return;
        }
        this.observedTemplateId = strJ;
        t0(template);
        TemplateEditSessionContext templateEditSessionContext = this.sessionContext;
        if (templateEditSessionContext == null || !templateEditSessionContext.j()) {
            N0();
        } else {
            N0();
        }
    }

    @Override // com.oplus.aiunit.vision.wg1
    public void K() {
        a.a.s(this);
        super.K();
        Job job = this.collectJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        this.collectJob = null;
        this.viewModel = null;
    }

    public final void K0() {
        String deviceMac;
        Context contextI = i();
        AppCompatActivity appCompatActivity = contextI instanceof AppCompatActivity ? (AppCompatActivity) contextI : null;
        if (appCompatActivity == null) {
            return;
        }
        Proto.DeviceInfo deviceInfo = this.l;
        if (deviceInfo == null || (deviceMac = deviceInfo.getDeviceMac()) == null) {
            deviceMac = this.p;
        }
        if (deviceMac == null || StringsKt.isBlank(deviceMac)) {
            hnp.g("TemplateEditPresenter", "openLinkageQuotaGuidance skip: mac is empty");
        } else {
            new LinkageQuotaDialog(appCompatActivity).show();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v9, types: [androidx.appcompat.app.AppCompatActivity] */
    public final void L0(String uniqueId, boolean isOn, boolean hasChanged, BaseWatchFaceBean wfBean, Context ctx, qnm template, TemplateUiState state, String packageName) {
        hnp.d("TemplateEditPresenter", "onSetCurrent path=repackInstall wfUniqueId=" + uniqueId + " isOn=" + isOn + " hasChanged=" + hasChanged + " wfBean=" + (wfBean != null));
        F0(this, "onSetCurrent path=repackInstall", null, null, Boolean.valueOf(wfBean != null), 6, null);
        this.pendingWristFreeScreenOnSync = true;
        enh.r(uniqueId, isOn);
        TemplateEditActivity templateEditActivity = ctx instanceof AppCompatActivity ? (AppCompatActivity) ctx : null;
        if (templateEditActivity == null) {
            return;
        }
        b1(true);
        TemplateEditActivity templateEditActivity2 = templateEditActivity instanceof TemplateEditActivity ? templateEditActivity : null;
        if (templateEditActivity2 != null) {
            templateEditActivity2.yd(true);
        }
        String string = ctx.getString(R$string.watch_face_store_install_waiting);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        l1(1, string, 0.0f, false);
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(templateEditActivity), Dispatchers.getIO(), null, new TemplateEditPresenter$prepareToInstall$1(this, templateEditActivity, template, state, packageName, ctx, uniqueId, null), 2, null);
    }

    public final void M0(TemplateUiState state) {
        StateFlow<List<TemplatePreviewFrame>> stateFlowA1;
        List<TemplatePreviewFrame> value;
        if (state.getUiIgnore().length() > 0) {
            hnp.d("TemplateEditPresenter", "rebuildPreview skip uiIgnore=" + state.getUiIgnore());
            return;
        }
        List<TemplatePreviewFrame> listB = bzm.a.b(state, this.l);
        if (listB.isEmpty()) {
            return;
        }
        if (listB.size() == 1 && ((TemplatePreviewFrame) CollectionsKt.first((List) listB)).e().isEmpty()) {
            TemplatePreviewFrame templatePreviewFrame = (TemplatePreviewFrame) CollectionsKt.first((List) listB);
            boolean z = templatePreviewFrame.getIsMultiImage() && !templatePreviewFrame.d().isEmpty();
            boolean zN = templatePreviewFrame.n();
            boolean zZ0 = z0(state);
            if (!z && !zN && !zZ0) {
                TemplateEditViewModel templateEditViewModel = this.viewModel;
                if (templateEditViewModel != null && (stateFlowA1 = templateEditViewModel.a1()) != null && (value = stateFlowA1.getValue()) != null) {
                    List<TemplatePreviewFrame> list = value;
                    if (!(list instanceof Collection) || !list.isEmpty()) {
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            if (!((TemplatePreviewFrame) it.next()).e().isEmpty()) {
                                hnp.d("TemplateEditPresenter", "rebuildPreview clear stale vp frames (had images -> empty)");
                                TemplateEditViewModel templateEditViewModel2 = this.viewModel;
                                if (templateEditViewModel2 != null) {
                                    templateEditViewModel2.K2(listB);
                                    return;
                                }
                                return;
                            }
                        }
                    }
                }
                hnp.a("TemplateEditPresenter", "rebuildPreview skip empty placeholder frame");
                return;
            }
            hnp.a("TemplateEditPresenter", "rebuildPreview multi backplate placeholder backplate=" + templatePreviewFrame.d().size());
        }
        TemplateEditViewModel templateEditViewModel3 = this.viewModel;
        if (templateEditViewModel3 != null) {
            templateEditViewModel3.K2(listB);
        }
    }

    public final void N0() {
        final String str = this.wfUniqueId;
        if (str == null) {
            return;
        }
        a.a.n(str, new Function1() { // from class: com.oplus.aiunit.vision.orm
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return TemplateEditPresenter.O0(this.i, str, ((Boolean) obj).booleanValue());
            }
        });
    }

    public final void P0(boolean isOn) {
        String str = this.wfUniqueId;
        if (str == null || StringsKt.isBlank(str)) {
            hnp.d("TemplateEditPresenter", "requestWristFreeScreenOnSync skip: no identity isOn=" + isOn);
            return;
        }
        if (v0(str, "requestWristFreeScreenOnSync") == null) {
            hnp.d("TemplateEditPresenter", "requestWristFreeScreenOnSync skip: wf not installed uid=" + str + " isOn=" + isOn);
            return;
        }
        hnp.d("TemplateEditPresenter", "requestWristFreeScreenOnSync send uid=" + str + " isOn=" + isOn);
        Z0(this, str, isOn, true, null, 8, null);
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x0035  */
    @Nullable
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final String Q0(@Nullable String widgetId, int slotIndex) {
        ufl uflVarN;
        String strK;
        String strT0;
        String strU0;
        String strI;
        u51 u51Var = this.q;
        if (u51Var == null || (uflVarN = u51Var.n()) == null || (strK = uflVarN.K()) == null || (strT0 = T0()) == null || (strU0 = U0()) == null) {
            return null;
        }
        if (widgetId == null) {
            strI = q1n.a.I(RangesKt.coerceAtLeast(slotIndex, 0));
        } else {
            if (StringsKt.isBlank(widgetId)) {
                widgetId = null;
            }
            if (widgetId == null || (strI = q1n.a.K(widgetId)) == null) {
            }
        }
        return q1n.a.B(strK, strT0, strU0, strI);
    }

    @Nullable
    public final String S0() {
        ufl uflVarN;
        String strK;
        String strT0;
        String strU0;
        u51 u51Var = this.q;
        if (u51Var == null || (uflVarN = u51Var.n()) == null || (strK = uflVarN.K()) == null || (strT0 = T0()) == null || (strU0 = U0()) == null) {
            return null;
        }
        return q1n.a.u(strK, strT0, strU0).getAbsolutePath();
    }

    public final String T0() {
        String packageName;
        TemplateEditSessionContext templateEditSessionContext = this.sessionContext;
        if (templateEditSessionContext != null && (packageName = templateEditSessionContext.getPackageName()) != null) {
            if (StringsKt.isBlank(packageName)) {
                packageName = null;
            }
            if (packageName != null) {
                return packageName;
            }
        }
        String str = this.currentPackageName;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return str;
    }

    public final String U0() {
        StateFlow<TemplateUiState> stateFlowG1;
        TemplateUiState value;
        String templateId;
        String templateId2;
        TemplateEditSessionContext templateEditSessionContext = this.sessionContext;
        if (templateEditSessionContext != null && (templateId2 = templateEditSessionContext.getTemplateId()) != null) {
            if (StringsKt.isBlank(templateId2)) {
                templateId2 = null;
            }
            if (templateId2 != null) {
                return templateId2;
            }
        }
        String str = this.observedTemplateId;
        if (str == null || StringsKt.isBlank(str)) {
            str = null;
        }
        if (str != null) {
            return str;
        }
        TemplateEditViewModel templateEditViewModel = this.viewModel;
        if (templateEditViewModel == null || (stateFlowG1 = templateEditViewModel.g1()) == null || (value = stateFlowG1.getValue()) == null || (templateId = value.getTemplateId()) == null || StringsKt.isBlank(templateId)) {
            return null;
        }
        return templateId;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final Object V0(AppCompatActivity appCompatActivity, qnm qnmVar, TemplateUiState templateUiState, String str, Continuation<? super ApplyExportResult> continuation) {
        String configFileName;
        StateFlow<Boolean> stateFlowH1;
        StateFlow<List<TemplatePreviewFrame>> stateFlowA1;
        StateFlow<TemplateUiState> stateFlowG1;
        TemplateUiState value;
        TemplateEditViewModel templateEditViewModel = this.viewModel;
        TemplateUiState templateUiState2 = (templateEditViewModel == null || (stateFlowG1 = templateEditViewModel.g1()) == null || (value = stateFlowG1.getValue()) == null) ? templateUiState : value;
        TemplateShareExportHelper templateShareExportHelper = TemplateShareExportHelper.a;
        String strE = this.q.n().E();
        Intrinsics.checkNotNullExpressionValue(strE, "getTemplateOutDirPath(...)");
        String strG = this.q.n().G();
        Intrinsics.checkNotNullExpressionValue(strG, "getTemplateRootDir(...)");
        String strK = this.q.n().K();
        Intrinsics.checkNotNullExpressionValue(strK, "getTemplateTempDirPath(...)");
        TemplateEditSessionContext templateEditSessionContext = this.sessionContext;
        if (templateEditSessionContext == null || (configFileName = templateEditSessionContext.getConfigFileName()) == null) {
            configFileName = "template.json";
        }
        String str2 = configFileName;
        List<TemplatePreviewFrame> value2 = null;
        kym kymVar = appCompatActivity instanceof kym ? (kym) appCompatActivity : null;
        TemplateEditViewModel templateEditViewModel2 = this.viewModel;
        if (templateEditViewModel2 != null && (stateFlowA1 = templateEditViewModel2.a1()) != null) {
            value2 = stateFlowA1.getValue();
        }
        List<TemplatePreviewFrame> list = value2;
        Proto.DeviceInfo deviceInfo = this.l;
        TemplateEditViewModel templateEditViewModel3 = this.viewModel;
        return templateShareExportHelper.b(appCompatActivity, qnmVar, templateUiState2, str, strE, strG, strK, str2, kymVar, list, deviceInfo, (Data.MAX_DATA_BYTES & 2048) != 0, (Data.MAX_DATA_BYTES & 4096) != 0 ? false : (templateEditViewModel3 == null || (stateFlowH1 = templateEditViewModel3.h1()) == null) ? false : stateFlowH1.getValue().booleanValue(), (Data.MAX_DATA_BYTES & 8192) != 0 ? TemplateExportMode.APPLY : null, continuation);
    }

    public final String W0(String packageName) {
        return this.q.n().E() + "/" + packageName + "/images/custom/preview.png";
    }

    @Nullable
    public final String X0(@NotNull String packageName) {
        ufl uflVarN;
        String strE;
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        u51 u51Var = this.q;
        if (u51Var != null && (uflVarN = u51Var.n()) != null && (strE = uflVarN.E()) != null) {
            File file = new File(strE, packageName);
            String absolutePath = file.getAbsolutePath();
            if (file.exists()) {
                return absolutePath;
            }
        }
        return null;
    }

    public final void Y0(String wfUnique, boolean isOn, boolean markSyncedOnSuccess, Function0<Unit> onSuccess) {
        hnp.d("TemplateEditPresenter", "presenter send sync wfUnique=" + wfUnique + " isOn=" + isOn);
        enh.r(wfUnique, isOn);
        iop.E(wfUnique, isOn).y(mqh.d()).t(oc0.b()).b(new f(markSyncedOnSuccess, this, wfUnique, onSuccess), new g(wfUnique));
    }

    public final void a1(boolean value) {
        if (this.isShareOrExportBusy == value) {
            return;
        }
        this.isShareOrExportBusy = value;
    }

    public final void c1(final Activity activity, ApplyExportResult exportResult) {
        long jK = ep7.k(exportResult.getOutResPath());
        if (jK <= 0) {
            return;
        }
        double d2 = ((jK / 1024.0d) / 100.0d) * 1.2d;
        hnp.d("TemplateEditPresenter", " speedKbPerSec 100.0 totalSeconds " + d2);
        if (d2 < 30.0d) {
            return;
        }
        final int iCoerceAtLeast = RangesKt.coerceAtLeast((int) Math.ceil(d2 / 60.0d), 1);
        activity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.qrm
            @Override // java.lang.Runnable
            public final void run() {
                TemplateEditPresenter.d1(activity, iCoerceAtLeast);
            }
        });
    }

    public final void e1() {
        final Context contextI = i();
        if (contextI != null) {
            final Activity activity = (Activity) contextI;
            activity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.srm
                @Override // java.lang.Runnable
                public final void run() {
                    TemplateEditPresenter.f1(this.i, activity, contextI);
                }
            });
        }
    }

    public final void i1() {
        final Context contextI = i();
        if (contextI != null) {
            final Activity activity = (Activity) contextI;
            activity.runOnUiThread(new Runnable() { // from class: com.oplus.aiunit.vision.vrm
                @Override // java.lang.Runnable
                public final void run() {
                    TemplateEditPresenter.j1(activity, contextI, this);
                }
            });
        }
    }

    public final void m1(int resultCode, WfStatusBean wfStatusBean) {
        StateFlow<Boolean> stateFlowH1;
        StateFlow<Boolean> stateFlowV0;
        if (resultCode != WfInstallExceptionType.NORMAL.getValue()) {
            b1(false);
            this.pendingWristFreeScreenOnSync = false;
            hnp.g("TemplateEditPresenter", "install fail clear pending resultCode=" + resultCode + " wfUniqueId=" + this.wfUniqueId);
            if (resultCode == WfInstallExceptionType.EXCEPTION_INSTALL_STACK_MAX_LIMIT.getValue()) {
                iin.e(WfInstallExceptionType.getTips(WfInstallExceptionType.forNumber(resultCode), String.valueOf(this.maxTaskLimit)));
            } else {
                iin.e(WfInstallExceptionType.getTips(resultCode));
            }
            String string = jf8.a().getString(R$string.watch_face_install_apply);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            l1(0, string, 0.0f, true);
            return;
        }
        int status = wfStatusBean.getStatus();
        if (status == 4) {
            l1(1, wfStatusBean.getProcess() + "%", wfStatusBean.getProcess(), false);
            return;
        }
        if (status == 6) {
            b1(false);
            TemplateEditViewModel templateEditViewModel = this.viewModel;
            if (templateEditViewModel != null) {
                templateEditViewModel.G1();
            }
            String string2 = jf8.a().getString(R$string.watch_face_store_install_appling);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            l1(0, string2, 0.0f, false);
            return;
        }
        if (status != 7) {
            return;
        }
        b1(false);
        TemplateEditViewModel templateEditViewModel2 = this.viewModel;
        if (templateEditViewModel2 == null || (stateFlowV0 = templateEditViewModel2.V0()) == null || !stateFlowV0.getValue().booleanValue()) {
            String string3 = jf8.a().getString(R$string.watch_face_install_had_apply);
            Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
            l1(0, string3, 0.0f, false);
        } else {
            String string4 = jf8.a().getString(R$string.watch_face_install_apply);
            Intrinsics.checkNotNullExpressionValue(string4, "getString(...)");
            l1(0, string4, 0.0f, true);
        }
        i1();
        if (!this.isTemplateSupportWristSwitch || !this.pendingWristFreeScreenOnSync) {
            hnp.a("TemplateEditPresenter", "HAD_INSTALL pending=false skip screenOn sync");
            return;
        }
        String str = this.wfUniqueId;
        TemplateEditViewModel templateEditViewModel3 = this.viewModel;
        boolean z = (templateEditViewModel3 == null || (stateFlowH1 = templateEditViewModel3.h1()) == null || !stateFlowH1.getValue().booleanValue()) ? false : true;
        hnp.d("TemplateEditPresenter", "HAD_INSTALL trigger screenOn sync pending=true wfUniqueId=" + str + " isOn=" + z);
        if (str == null || StringsKt.isBlank(str)) {
            this.pendingWristFreeScreenOnSync = false;
            hnp.g("TemplateEditPresenter", "HAD_INSTALL skip sync: empty wfUniqueId");
        } else {
            this.pendingWristFreeScreenOnSync = false;
            Z0(this, str, z, true, null, 8, null);
        }
    }

    public final void q0(String packageName) {
        TemplateEditViewModel templateEditViewModel;
        this.currentPackageName = packageName;
        String strGenerateWfUnique = BaseWatchFaceBean.generateWfUnique(packageName);
        this.wfUniqueId = strGenerateWfUnique;
        hnp.d("TemplateEditPresenter", "applyPackageIdentity pkg=" + packageName + " uid=" + strGenerateWfUnique);
        String str = this.wfUniqueId;
        if (str != null) {
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str == null || (templateEditViewModel = this.viewModel) == null) {
                return;
            }
            templateEditViewModel.B0(str);
        }
    }

    public final void r0(@NotNull TemplateEditSessionContext session) {
        String packageName;
        Intrinsics.checkNotNullParameter(session, "session");
        this.sessionContext = session;
        hnp.d("TemplateEditPresenter", "bindSessionContext reEdit=" + session.j() + " pkg=" + session.getPackageName() + " configFile=" + session.getConfigFileName());
        if (!session.j() || (packageName = session.getPackageName()) == null || StringsKt.isBlank(packageName)) {
            return;
        }
        q0(session.getPackageName());
        F0(this, "bindSessionContext reEdit", null, null, null, 14, null);
        N0();
    }

    public final void s0(@NotNull TemplateEditViewModel vm) {
        Intrinsics.checkNotNullParameter(vm, "vm");
        if (this.viewModel == vm) {
            return;
        }
        this.viewModel = vm;
        vm.F2(this.isTransferring);
        String str = this.wfUniqueId;
        if (str != null) {
            if (StringsKt.isBlank(str)) {
                str = null;
            }
            if (str != null) {
                vm.B0(str);
            }
        }
        Job job = this.collectJob;
        if (job != null) {
            Job.DefaultImpls.cancel$default(job, (CancellationException) null, 1, (Object) null);
        }
        Context contextI = i();
        AppCompatActivity appCompatActivity = contextI instanceof AppCompatActivity ? (AppCompatActivity) contextI : null;
        if (appCompatActivity == null) {
            return;
        }
        this.collectJob = BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(appCompatActivity), null, null, new TemplateEditPresenter$bindViewModel$3(vm, this, null), 3, null);
    }

    public final void t0(qnm template) {
        String str;
        if (template == null || template.j() == null) {
            return;
        }
        String str2 = this.currentPackageName;
        if (str2 == null || StringsKt.isBlank(str2) || (str = this.wfUniqueId) == null || StringsKt.isBlank(str)) {
            TemplateEditSessionContext templateEditSessionContext = this.sessionContext;
            if (templateEditSessionContext != null && templateEditSessionContext.j()) {
                TemplateEditSessionContext templateEditSessionContext2 = this.sessionContext;
                String packageName = templateEditSessionContext2 != null ? templateEditSessionContext2.getPackageName() : null;
                if (packageName != null && !StringsKt.isBlank(packageName)) {
                    TemplateEditSessionContext templateEditSessionContext3 = this.sessionContext;
                    Intrinsics.checkNotNull(templateEditSessionContext3);
                    String packageName2 = templateEditSessionContext3.getPackageName();
                    Intrinsics.checkNotNull(packageName2);
                    q0(packageName2);
                    return;
                }
            }
            q0("com.heytap.wearable.enginewf.creation.template_" + System.currentTimeMillis());
        }
    }

    public final void u0(@Nullable qnm template) {
        t0(template);
    }

    public final BaseWatchFaceBean v0(String uniqueId, String reason) {
        Object objM4889constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(nto.a(this.q, uniqueId));
        } catch (Throwable th) {
            Result.Companion companion2 = Result.INSTANCE;
            objM4889constructorimpl = Result.m4889constructorimpl(ResultKt.createFailure(th));
        }
        Throwable thM4892exceptionOrNullimpl = Result.m4892exceptionOrNullimpl(objM4889constructorimpl);
        if (thM4892exceptionOrNullimpl != null) {
            hnp.g("TemplateEditPresenter", "findWfBean failed in " + reason + ", fail-open: " + thM4892exceptionOrNullimpl.getMessage());
            objM4889constructorimpl = null;
        }
        return (BaseWatchFaceBean) objM4889constructorimpl;
    }

    @Nullable
    public final String w0() {
        String str = this.currentPackageName;
        if (str == null || StringsKt.isBlank(str)) {
            return null;
        }
        return str;
    }

    public final ufl x0() {
        return this.q.n();
    }

    public final boolean y0(TemplateUiState state) {
        List<TemplateImageItem> listB = jzm.a.b(state);
        if (listB.isEmpty()) {
            return false;
        }
        List<TemplateImageItem> list = listB;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        for (TemplateImageItem templateImageItem : list) {
            if (templateImageItem.isVideoSlot()) {
                String sourceUri = templateImageItem.getSourceUri();
                if (sourceUri != null && !StringsKt.isBlank(sourceUri)) {
                    return true;
                }
                stm stmVar = stm.a;
                String strN = stmVar.n(templateImageItem);
                if (strN != null && !StringsKt.isBlank(strN)) {
                    return true;
                }
                String strL = stmVar.l(templateImageItem);
                if (strL != null && !StringsKt.isBlank(strL)) {
                    return true;
                }
            } else {
                String strN2 = stm.a.n(templateImageItem);
                if (strN2 != null && !StringsKt.isBlank(strN2)) {
                    return true;
                }
                String userImagePath = templateImageItem.getUserImagePath();
                if (userImagePath != null && !StringsKt.isBlank(userImagePath)) {
                    return true;
                }
            }
        }
        return false;
    }

    public final boolean z0(TemplateUiState state) {
        String previewPath;
        rpp widgetPalette;
        if (!nva.a.e(state.getTemplate())) {
            return false;
        }
        qnm template = state.getTemplate();
        List<WidgetSlot> listD = (template == null || (widgetPalette = template.getWidgetPalette()) == null) ? null : widgetPalette.d();
        if (listD == null) {
            listD = CollectionsKt.emptyList();
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : listD) {
            if (((WidgetSlot) obj).getIsLinkage()) {
                arrayList.add(obj);
            }
        }
        ArrayList arrayList2 = new ArrayList(CollectionsKt.collectionSizeOrDefault(arrayList, 10));
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            arrayList2.add(((WidgetSlot) it.next()).getSlotId());
        }
        Set set = CollectionsKt.toSet(arrayList2);
        if (set.isEmpty()) {
            return false;
        }
        List<TemplateWidgetSlotState> listB = state.getWidget().b();
        if ((listB instanceof Collection) && listB.isEmpty()) {
            return false;
        }
        for (TemplateWidgetSlotState templateWidgetSlotState : listB) {
            if (set.contains(templateWidgetSlotState.getSlotId()) && templateWidgetSlotState.getEnabled() && (previewPath = templateWidgetSlotState.getPreviewPath()) != null && !StringsKt.isBlank(previewPath)) {
                return true;
            }
        }
        return false;
    }
}
