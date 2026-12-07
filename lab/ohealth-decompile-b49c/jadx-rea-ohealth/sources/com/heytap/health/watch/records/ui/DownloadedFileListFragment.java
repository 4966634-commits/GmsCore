package com.heytap.health.watch.records.ui;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import android.view.View;
import android.widget.TextView;
import androidx.exifinterface.media.ExifInterface;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.LifecycleOwnerKt;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.watch.records.R$drawable;
import com.heytap.health.watch.records.R$id;
import com.heytap.health.watch.records.R$layout;
import com.heytap.health.watch.records.R$string;
import com.heytap.health.watch.records.bean.RecordFileTaskInfo;
import com.heytap.health.watch.records.ui.DownloadedFileListFragment;
import com.oplus.aiunit.vision.PageExceptionState;
import com.oplus.aiunit.vision.RecordFileDbBean;
import com.oplus.aiunit.vision.RecordFileInfoWrap;
import com.oplus.aiunit.vision.a4h;
import com.oplus.aiunit.vision.add;
import com.oplus.aiunit.vision.e96;
import com.oplus.aiunit.vision.emg;
import com.oplus.aiunit.vision.fw8;
import com.oplus.aiunit.vision.iin;
import com.oplus.aiunit.vision.ocd;
import com.oplus.aiunit.vision.odd;
import com.oplus.aiunit.vision.rfl;
import com.oplus.aiunit.vision.xpl;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u0000 '2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\b0\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0019\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J'\u0010\u0016\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0013\u001a\u00020\u00112\u0006\u0010\u0015\u001a\u00020\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u0019\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001d\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001d\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u000e2\u0006\u0010\u0018\u001a\u00020\u00042\u0006\u0010\u001c\u001a\u00020\tH\u0016¢\u0006\u0004\b\u001e\u0010\u001bJ\u000f\u0010 \u001a\u00020\u001fH\u0014¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0011H\u0014¢\u0006\u0004\b\"\u0010#J\u0017\u0010$\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\tH\u0002¢\u0006\u0004\b$\u0010%J\u0017\u0010&\u001a\u00020\u000e2\u0006\u0010\u0019\u001a\u00020\tH\u0002¢\u0006\u0004\b&\u0010%¨\u0006)"}, d2 = {"Lcom/heytap/health/watch/records/ui/DownloadedFileListFragment;", "Lcom/heytap/health/watch/records/ui/BaseFileListFragment;", "<init>", "()V", "", TtmlNode.START, "size", "Lcom/oplus/aiunit/vision/ocd;", "", "Lcom/oplus/aiunit/vision/hjg;", "q1", "(II)Lcom/oplus/aiunit/vision/ocd;", "Lcom/heytap/health/watch/records/bean/RecordFileTaskInfo;", "taskInfo", "", "n1", "(Lcom/heytap/health/watch/records/bean/RecordFileTaskInfo;)V", "", "nodeId", "fileName", "", "fileId", "k1", "(Ljava/lang/String;Ljava/lang/String;J)V", "position", "wrap", ExifInterface.LONGITUDE_WEST, "(ILcom/oplus/aiunit/vision/hjg;)V", "recordFileInfo", "z", "x", "Lcom/oplus/aiunit/vision/r4e;", "M0", "()Lcom/oplus/aiunit/vision/r4e;", "I0", "()Ljava/lang/String;", "N1", "(Lcom/oplus/aiunit/vision/hjg;)V", "S1", "y", CmcdData.OBJECT_TYPE_AUDIO_ONLY, "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
@SourceDebugExtension({"SMAP\nDownloadedFileListFragment.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DownloadedFileListFragment.kt\ncom/heytap/health/watch/records/ui/DownloadedFileListFragment\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,177:1\n1563#2:178\n1634#2,3:179\n*S KotlinDebug\n*F\n+ 1 DownloadedFileListFragment.kt\ncom/heytap/health/watch/records/ui/DownloadedFileListFragment\n*L\n31#1:178\n31#1:179,3\n*E\n"})
/* loaded from: classes2.dex */
public final class DownloadedFileListFragment extends BaseFileListFragment {
    public static final void L1(DialogInterface dialogInterface, int i) {
    }

    public static final void R1(DownloadedFileListFragment downloadedFileListFragment, int i, int i2, add emitter) {
        Unit unit;
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        String currentNodeId = downloadedFileListFragment.getCurrentNodeId();
        if (currentNodeId != null) {
            List<RecordFileDbBean> listE = com.heytap.health.watch.records.db.a.a.e(currentNodeId, i, (i2 - 1) * i);
            if (listE != null) {
                List<RecordFileDbBean> list = listE;
                ArrayList arrayList = new ArrayList(CollectionsKt.collectionSizeOrDefault(list, 10));
                Iterator<T> it = list.iterator();
                while (it.hasNext()) {
                    arrayList.add(new RecordFileInfoWrap((RecordFileDbBean) it.next(), null, null, 0, null, false, null, null, 254, null));
                }
                emitter.onNext(arrayList);
                emitter.onComplete();
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit != null) {
                return;
            }
        }
        emitter.onError(new Throwable("node is disconnect."));
    }

    @Override // com.heytap.health.watch.records.ui.BaseFileListFragment
    @NotNull
    public String I0() {
        return "DownloadedFileListFragment";
    }

    @Override // com.heytap.health.watch.records.ui.BaseFileListFragment
    @NotNull
    public PageExceptionState M0() {
        return new PageExceptionState(R$drawable.record_manager_no_downloaded_files, R$string.record_manager_exception_no_downloaded_files);
    }

    public final void N1(RecordFileInfoWrap wrap) {
        emg emgVar = emg.a;
        Uri uriG = emgVar.g(wrap.getRecordFileInfo());
        if (uriG == null) {
            a4h.b("DownloadedFileListFragment", "Failed to get URI for file: " + wrap.getRecordFileInfo().getFileName());
            iin.e(getString(R$string.record_manager_file_not_found));
            return;
        }
        if (!emgVar.i(wrap.getRecordFileInfo())) {
            a4h.b("DownloadedFileListFragment", "File does not exist: " + wrap.getRecordFileInfo().getPath());
            iin.e(getString(R$string.record_manager_file_not_found));
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.setDataAndType(uriG, "audio/*");
            intent.addFlags(1);
            startActivity(intent);
            a4h.a("DownloadedFileListFragment", "Opened audio player with URI: " + uriG);
        } catch (Exception e) {
            a4h.b("DownloadedFileListFragment", "Failed to open audio player " + e);
        }
    }

    public final void S1(RecordFileInfoWrap wrap) {
        CharSequence title;
        emg emgVar = emg.a;
        Uri uriG = emgVar.g(wrap.getRecordFileInfo());
        if (uriG == null) {
            a4h.b("DownloadedFileListFragment", "Failed to get URI for file: " + wrap.getRecordFileInfo().getFileName());
            iin.e(getString(R$string.record_manager_file_not_found));
            return;
        }
        if (!emgVar.i(wrap.getRecordFileInfo())) {
            a4h.b("DownloadedFileListFragment", "File does not exist: " + wrap.getRecordFileInfo().getPath());
            iin.e(getString(R$string.record_manager_file_not_found));
            return;
        }
        try {
            Intent intent = new Intent("android.intent.action.SEND");
            intent.setType("audio/*");
            intent.putExtra("android.intent.extra.STREAM", uriG);
            intent.addFlags(1);
            FragmentActivity activity = getActivity();
            if (activity == null || (title = activity.getTitle()) == null) {
                title = "";
            }
            startActivity(Intent.createChooser(intent, title));
            a4h.a("DownloadedFileListFragment", "Opened share chooser with URI: " + uriG);
        } catch (Exception e) {
            a4h.b("DownloadedFileListFragment", "Failed to open share chooser " + e);
            iin.e(getString(R$string.record_manager_share_fail));
        }
    }

    @Override // com.heytap.health.watch.records.ui.BaseFileListFragment, com.heytap.health.watch.records.ui.RecordFileStatusAdapter.b
    public void W(int position, @NotNull RecordFileInfoWrap wrap) {
        Intrinsics.checkNotNullParameter(wrap, "wrap");
        a4h.a("DownloadedFileListFragment", "onItemInfoClick " + position + " info " + wrap);
        View viewInflate = View.inflate(requireContext(), R$layout.dialog_record_detail_info_dialog, null);
        ((TextView) viewInflate.findViewById(R$id.tv_file_title_value)).setText(wrap.getRecordFileInfo().getFileName());
        TextView textView = (TextView) viewInflate.findViewById(R$id.tv_file_time_value);
        xpl xplVar = xpl.a;
        textView.setText(xplVar.d(wrap.getRecordFileInfo().getModifyTime()));
        ((TextView) viewInflate.findViewById(R$id.tv_file_size_value)).setText(rfl.a.a(wrap.getRecordFileInfo().getFileSize()));
        TextView textView2 = (TextView) viewInflate.findViewById(R$id.tv_file_path_value);
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        textView2.setText(xplVar.e(contextRequireContext, wrap.getRecordFileInfo().getPath()));
        e96 e96Var = e96.a;
        Context contextRequireContext2 = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
        int i = R$string.record_manager_detail_info_title;
        Intrinsics.checkNotNull(viewInflate);
        e96Var.d(contextRequireContext2, i, viewInflate, R$string.record_manager_detail_close, new DialogInterface.OnClickListener() { // from class: com.oplus.aiunit.vision.jk6
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i2) {
                DownloadedFileListFragment.L1(dialogInterface, i2);
            }
        });
    }

    @Override // com.heytap.health.watch.records.ui.BaseFileListFragment
    public void k1(@NotNull String nodeId, @NotNull String fileName, long fileId) {
        Intrinsics.checkNotNullParameter(nodeId, "nodeId");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        BuildersKt__Builders_commonKt.launch$default(LifecycleOwnerKt.getLifecycleScope(this), fw8.a.f(), null, new DownloadedFileListFragment$onRecordDeleted$1(this, fileId, null), 2, null);
    }

    @Override // com.heytap.health.watch.records.ui.BaseFileListFragment
    public void n1(@Nullable RecordFileTaskInfo taskInfo) {
        a4h.a("DownloadedFileListFragment", "onRecordStatusChanged taskInfo " + taskInfo);
        if (taskInfo == null || !taskInfo.isComplete()) {
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(CoroutineScopeKt.CoroutineScope(Dispatchers.getIO()), null, null, new DownloadedFileListFragment$onRecordStatusChanged$1$1(this, taskInfo, null), 3, null);
    }

    @Override // com.heytap.health.watch.records.ui.BaseFileListFragment
    @NotNull
    public ocd<List<RecordFileInfoWrap>> q1(final int start, final int size) {
        ocd<List<RecordFileInfoWrap>> ocdVarQ = ocd.q(new odd() { // from class: com.oplus.aiunit.vision.kk6
            @Override // com.oplus.aiunit.vision.odd
            public final void a(add addVar) {
                DownloadedFileListFragment.R1(this.a, size, start, addVar);
            }
        });
        Intrinsics.checkNotNullExpressionValue(ocdVarQ, "create(...)");
        return ocdVarQ;
    }

    @Override // com.heytap.health.watch.records.ui.BaseFileListFragment, com.heytap.health.watch.records.ui.RecordFileStatusAdapter.b
    public void x(int position, @NotNull RecordFileInfoWrap recordFileInfo) {
        Intrinsics.checkNotNullParameter(recordFileInfo, "recordFileInfo");
        a4h.a("DownloadedFileListFragment", "onItemShareClick " + position + " info " + recordFileInfo);
        S1(recordFileInfo);
    }

    @Override // com.heytap.health.watch.records.ui.BaseFileListFragment, com.heytap.health.watch.records.ui.RecordFileStatusAdapter.b
    public void z(int position, @NotNull RecordFileInfoWrap recordFileInfo) {
        Intrinsics.checkNotNullParameter(recordFileInfo, "recordFileInfo");
        a4h.a("DownloadedFileListFragment", "onItemClick " + position + " info " + recordFileInfo);
        N1(recordFileInfo);
    }
}
