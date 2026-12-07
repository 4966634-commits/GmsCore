package com.heytap.health.watch.records.viewmodel;

import androidx.lifecycle.MutableLiveData;
import androidx.media3.exoplayer.upstream.CmcdData;
import androidx.media3.extractor.text.ttml.TtmlNode;
import com.heytap.health.base.base.BaseViewModel;
import com.heytap.health.watch.records.bean.RecordFileTaskInfo;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0015\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\n\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00042\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0010\u001a\u00020\t2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0015\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014R*\u0010\u001b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u001c\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0014R*\u0010!\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001e\u0010\u0014\u001a\u0004\b\u001f\u0010\u0018\"\u0004\b \u0010\u001aR\u001c\u0010#\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0014R*\u0010&\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00128\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b$\u0010\u0014\u001a\u0004\b$\u0010\u0018\"\u0004\b%\u0010\u001a¨\u0006'"}, d2 = {"Lcom/heytap/health/watch/records/viewmodel/RecordChangedViewModel;", "Lcom/heytap/health/base/base/BaseViewModel;", "<init>", "()V", "", "nodeId", "fileName", "", "fileId", "", "t", "(Ljava/lang/String;Ljava/lang/String;J)V", "Lcom/heytap/health/watch/records/bean/RecordFileTaskInfo;", "taskInfo", "u", "(Lcom/heytap/health/watch/records/bean/RecordFileTaskInfo;)V", CmcdData.STREAMING_FORMAT_SS, "(Ljava/lang/String;)V", "Landroidx/lifecycle/MutableLiveData;", "j", "Landroidx/lifecycle/MutableLiveData;", "_fileTaskInfoData", "k", "r", "()Landroidx/lifecycle/MutableLiveData;", "setFileTaskInfoData", "(Landroidx/lifecycle/MutableLiveData;)V", "fileTaskInfoData", CmcdData.STREAM_TYPE_LIVE, "_fileDeletedInfoData", CmcdData.OBJECT_TYPE_MANIFEST, TtmlNode.TAG_P, "setFileDeletedInfoData", "fileDeletedInfoData", "n", "_autoSyncData", "o", "setAutoSyncData", "autoSyncData", "recordfilemanager_impl_release"}, k = 1, mv = {2, 2, 0}, xi = 48)
/* loaded from: classes2.dex */
public final class RecordChangedViewModel extends BaseViewModel {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<RecordFileTaskInfo> _fileTaskInfoData;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public MutableLiveData<RecordFileTaskInfo> fileTaskInfoData;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<RecordFileTaskInfo> _fileDeletedInfoData;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public MutableLiveData<RecordFileTaskInfo> fileDeletedInfoData;

    /* renamed from: n, reason: from kotlin metadata */
    @NotNull
    public final MutableLiveData<String> _autoSyncData;

    /* renamed from: o, reason: from kotlin metadata */
    @NotNull
    public MutableLiveData<String> autoSyncData;

    public RecordChangedViewModel() {
        MutableLiveData<RecordFileTaskInfo> mutableLiveData = new MutableLiveData<>();
        this._fileTaskInfoData = mutableLiveData;
        this.fileTaskInfoData = mutableLiveData;
        MutableLiveData<RecordFileTaskInfo> mutableLiveData2 = new MutableLiveData<>();
        this._fileDeletedInfoData = mutableLiveData2;
        this.fileDeletedInfoData = mutableLiveData2;
        MutableLiveData<String> mutableLiveData3 = new MutableLiveData<>();
        this._autoSyncData = mutableLiveData3;
        this.autoSyncData = mutableLiveData3;
    }

    @NotNull
    public final MutableLiveData<String> o() {
        return this.autoSyncData;
    }

    @NotNull
    public final MutableLiveData<RecordFileTaskInfo> p() {
        return this.fileDeletedInfoData;
    }

    @NotNull
    public final MutableLiveData<RecordFileTaskInfo> r() {
        return this.fileTaskInfoData;
    }

    public final void s(@Nullable String nodeId) {
        this.autoSyncData.postValue(nodeId);
    }

    public final void t(@Nullable String nodeId, @Nullable String fileName, long fileId) {
        RecordFileTaskInfo recordFileTaskInfo = new RecordFileTaskInfo(null, 0, null, null, 0, 0, false, null, 0L, 511, null);
        recordFileTaskInfo.setNodeId(nodeId);
        recordFileTaskInfo.setFileName(fileName);
        recordFileTaskInfo.setFileId(fileId);
        this.fileDeletedInfoData.postValue(recordFileTaskInfo);
    }

    public final void u(@Nullable RecordFileTaskInfo taskInfo) {
        this.fileTaskInfoData.postValue(taskInfo);
    }
}
