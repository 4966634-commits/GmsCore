package com.oplus.aiunit.core.base;

import android.content.Context;
import android.os.Bundle;
import android.os.Trace;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import com.oplus.aiunit.core.ConfigPackage;
import com.oplus.aiunit.core.FramePackage;
import com.oplus.aiunit.core.FrameUnit;
import com.oplus.aiunit.core.ParamPackage;
import com.oplus.aiunit.core.base.FrameDetector;
import com.oplus.aiunit.core.callback.IAIMessenger;
import com.oplus.aiunit.core.callback.IProcessCallback;
import com.oplus.aiunit.core.data.AIConfig;
import com.oplus.aiunit.core.protocol.common.ErrorCode;
import com.oplus.aiunit.core.service.IServiceManager;
import com.oplus.aiunit.vision.cp5;
import com.oplus.aiunit.vision.i78;
import com.oplus.aiunit.vision.j78;
import com.oplus.aiunit.vision.l1;
import com.oplus.aiunit.vision.lze;
import com.oplus.aiunit.vision.m1;
import com.oplus.aiunit.vision.o1;
import com.oplus.aiunit.vision.p1;
import com.oplus.aiunit.vision.q1;
import com.oplus.aiunit.vision.r1;
import com.oplus.aiunit.vision.u78;
import com.oplus.aiunit.vision.w0o;
import com.oplus.aiunit.vision.y7e;
import com.oplus.aiunit.vision.yo5;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.function.Consumer;

/* loaded from: classes7.dex */
public abstract class FrameDetector<I extends i78, O extends j78> extends l1 implements m1<I, O> {
    private static final String IPC_NAME_CANCEL = "process_cancel_callback";
    private static final int MAX_THREAD_SIZE = 3;
    private static final String TAG = "FrameDetector";
    protected static volatile ExecutorService mExecutor;
    protected final Context mContext;
    protected String mDetectName;
    private final IServiceManager mServiceManager = IServiceManager.getInstance();
    private final List<cp5> mStateCallbackList = new CopyOnWriteArrayList();
    private final cp5 mInnerStateCallback = new a();
    private IAIMessenger mMessenger = null;
    protected y7e mParameters = null;
    private final IProcessCallback mIpcCancel = new InnerProcessCallback(this, IPC_NAME_CANCEL);
    private final AtomicInteger mProcessCancelling = new AtomicInteger(0);

    public static class InnerProcessCallback<I extends i78, O extends j78> extends IProcessCallback.Stub {
        String ipcName;
        WeakReference<FrameDetector<I, O>> weakDetector;

        public InnerProcessCallback(FrameDetector<I, O> frameDetector, @NonNull String str) {
            this.weakDetector = new WeakReference<>(frameDetector);
            this.ipcName = str;
        }

        @Override // com.oplus.aiunit.core.callback.IProcessCallback
        public String name() {
            String str = this.ipcName;
            return str != null ? str : "ipc";
        }

        @Override // com.oplus.aiunit.core.callback.IProcessCallback
        public int onCallback(ParamPackage paramPackage) {
            WeakReference<FrameDetector<I, O>> weakReference = this.weakDetector;
            FrameDetector<I, O> frameDetector = weakReference != null ? weakReference.get() : null;
            StringBuilder sb = new StringBuilder("onCallback$");
            sb.append(name());
            sb.append(" -> ");
            sb.append(frameDetector != null);
            o1.a(FrameDetector.TAG, sb.toString());
            if (frameDetector != null) {
                return frameDetector.doIPC(name(), paramPackage);
            }
            return 0;
        }
    }

    public class a implements cp5 {
        public a() {
        }

        @Override // com.oplus.aiunit.vision.cp5
        public void c(@NonNull final String str, final int i, @Nullable final String str2) {
            o1.n(FrameDetector.TAG, "onAllFail: " + FrameDetector.this.mDetectName + ", err = " + i + ", msg = " + str2);
            FrameDetector.this.stopInternal();
            FrameDetector.this.mStateCallbackList.forEach(new Consumer() { // from class: com.oplus.aiunit.vision.d78
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((cp5) obj).c(str, i, str2);
                }
            });
        }

        @Override // com.oplus.aiunit.vision.cp5
        public void d(@NonNull final String str) {
            o1.n(FrameDetector.TAG, "onAllDestroy: " + FrameDetector.this.mDetectName);
            FrameDetector.this.stopInternal();
            FrameDetector.this.mStateCallbackList.forEach(new Consumer() { // from class: com.oplus.aiunit.vision.b78
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((cp5) obj).d(str);
                }
            });
        }

        @Override // com.oplus.aiunit.vision.cp5
        public void e(@NonNull final AIConfig aIConfig) {
            o1.f(FrameDetector.TAG, "onStart: " + FrameDetector.this.mDetectName);
            FrameDetector.this.mStateCallbackList.forEach(new Consumer() { // from class: com.oplus.aiunit.vision.c78
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((cp5) obj).e(aIConfig);
                }
            });
        }

        @Override // com.oplus.aiunit.vision.cp5
        public void f(@NonNull final AIConfig aIConfig, final int i, @Nullable final String str) {
            o1.n(FrameDetector.TAG, "onOneFail: " + FrameDetector.this.mDetectName + ", err = " + i + ", msg = " + str);
            FrameDetector.this.mStateCallbackList.forEach(new Consumer() { // from class: com.oplus.aiunit.vision.f78
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((cp5) obj).f(aIConfig, i, str);
                }
            });
        }

        @Override // com.oplus.aiunit.vision.cp5
        public void h(@NonNull final AIConfig aIConfig) {
            o1.f(FrameDetector.TAG, "onOneDestroy: " + FrameDetector.this.mDetectName);
            FrameDetector.this.mStateCallbackList.forEach(new Consumer() { // from class: com.oplus.aiunit.vision.g78
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((cp5) obj).h(aIConfig);
                }
            });
        }

        @Override // com.oplus.aiunit.vision.cp5
        public void onStart() {
            o1.f(FrameDetector.TAG, "onStart: " + FrameDetector.this.mDetectName);
            FrameDetector.this.mStateCallbackList.forEach(new Consumer() { // from class: com.oplus.aiunit.vision.e78
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    ((cp5) obj).onStart();
                }
            });
        }
    }

    public FrameDetector(Context context, String str) {
        this.mContext = context;
        this.mDetectName = str;
        o1.a(TAG, "<init> " + this.mDetectName);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void b(FrameDetector frameDetector, i78 i78Var, lze lzeVar) {
        j78 j78VarCreateOutputSlot = frameDetector.createOutputSlot();
        ErrorCode errorCodeProcess = frameDetector.process(i78Var, j78VarCreateOutputSlot);
        if (lzeVar != 0) {
            lzeVar.a(j78VarCreateOutputSlot, errorCodeProcess.value());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int doIPC(String str, ParamPackage paramPackage) {
        if (!str.equals(IPC_NAME_CANCEL)) {
            return 0;
        }
        int i = this.mProcessCancelling.get();
        o1.a(TAG, "doIPC " + str + " state = " + i);
        paramPackage.setParam("package::process_cancelling", Integer.valueOf(i));
        return 0;
    }

    private void removeInnerCallback() {
        o1.f(TAG, "removeInnerCallback " + this.mServiceManager.h(getName(), this.mInnerStateCallback));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int startDetectInternal(cp5 cp5Var) {
        o1.a(TAG, "startDetectInternal " + this.mDetectName);
        try {
            if (Trace.isEnabled()) {
                Trace.beginSection("FrameDetector(" + this.mDetectName + ")#startDetectInternal");
            }
            com.oplus.aiunit.core.data.a aVarC = q1.c(this.mContext, this.mDetectName, getExtras());
            if (!aVarC.getIsSupport()) {
                int state = aVarC.getState();
                o1.n(TAG, "start remote not support for state = " + state);
                int iValue = w0o.a(state).value();
                if (Trace.isEnabled()) {
                    Trace.endSection();
                }
                return iValue;
            }
            try {
                ConfigPackage configPackageCreateConfigPackage = createConfigPackage();
                if (configPackageCreateConfigPackage != null && configPackageCreateConfigPackage.getParamPackage() != null && this.mParameters != null) {
                    configPackageCreateConfigPackage.getParamPackage().mergeParam(this.mParameters.applyParam());
                }
                int iE = this.mServiceManager.e(configPackageCreateConfigPackage, this.mDetectName, cp5Var);
                if (Trace.isEnabled()) {
                    Trace.endSection();
                }
                return iE;
            } catch (Exception e) {
                o1.d(TAG, "start remote failed.", e);
                int iValue2 = ErrorCode.kErrorInvalidServiceState.value();
                if (Trace.isEnabled()) {
                    Trace.endSection();
                }
                return iValue2;
            }
        } catch (Throwable th) {
            if (Trace.isEnabled()) {
                Trace.endSection();
            }
            throw th;
        }
    }

    private int startDetectInternalWithConfig(cp5 cp5Var) {
        try {
            return this.mServiceManager.e(applyConfigPackage(), this.mDetectName, cp5Var);
        } catch (Throwable th) {
            o1.c(TAG, "startDetectInternalWithConfig " + th.getMessage());
            return ErrorCode.kErrorProcessFail.value();
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public int stopInternal() {
        o1.f(TAG, "stopInternal");
        this.mProcessCancelling.set(1);
        try {
            try {
                return this.mServiceManager.i(destroyConfigPackage(), getName());
            } catch (Exception e) {
                o1.c(TAG, "stopInternal RemoteException " + e);
                removeInnerCallback();
                return ErrorCode.kErrorInvalidServiceState.value();
            }
        } finally {
            removeInnerCallback();
        }
    }

    public void addCallback(@NonNull cp5 cp5Var) {
        if (this.mStateCallbackList.contains(cp5Var)) {
            return;
        }
        this.mStateCallbackList.add(cp5Var);
    }

    public ConfigPackage applyConfigPackage() {
        ConfigPackage configPackage = super.getConfigPackage();
        if (configPackage == null) {
            o1.f(TAG, "applyConfigPackage: need to recreate config package");
            configPackage = createConfigPackage();
            if (configPackage != null && configPackage.getParamPackage() != null && this.mParameters != null) {
                configPackage.getParamPackage().mergeParam(this.mParameters.applyParam());
            }
        }
        return configPackage;
    }

    @Override // com.oplus.aiunit.vision.l1
    @Nullable
    public FramePackage applyFramePackage() {
        applyConfigPackage();
        final FramePackage framePackageApplyFramePackage = super.applyFramePackage();
        if (framePackageApplyFramePackage != null) {
            final Bundle bundleC = p1.c(this.mContext);
            bundleC.keySet().forEach(new Consumer() { // from class: com.oplus.aiunit.vision.y68
                @Override // java.util.function.Consumer
                public final void accept(Object obj) {
                    String str = (String) obj;
                    framePackageApplyFramePackage.setParam(str, bundleC.get(str));
                }
            });
            framePackageApplyFramePackage.getParamPackage().setDetectorExtras(getExtras());
            framePackageApplyFramePackage.setParam("package::unit_api_level", Integer.valueOf(getApiLevel()));
            framePackageApplyFramePackage.setParam("package::unit_name", this.mDetectName);
        }
        return framePackageApplyFramePackage;
    }

    public Boolean checkActive() {
        boolean zD = this.mServiceManager.d(this.mDetectName);
        o1.f(TAG, "checkActive: " + zD);
        return Boolean.valueOf(zD);
    }

    public void clearCallbacks() {
        this.mStateCallbackList.clear();
    }

    @Override // com.oplus.aiunit.vision.l1
    public ConfigPackage createConfigPackage() {
        o1.a(TAG, "createConfigPackage " + this.mDetectName);
        ConfigPackage configPackageCreateConfigPackage = super.createConfigPackage();
        final Bundle bundleC = p1.c(this.mContext);
        final ParamPackage paramPackage = configPackageCreateConfigPackage.getParamPackage();
        bundleC.keySet().forEach(new Consumer() { // from class: com.oplus.aiunit.vision.z68
            @Override // java.util.function.Consumer
            public final void accept(Object obj) {
                String str = (String) obj;
                paramPackage.setParam(str, bundleC.get(str));
            }
        });
        paramPackage.setDetectorExtras(getExtras());
        paramPackage.setParam("package::unit_api_level", Integer.valueOf(getApiLevel()));
        paramPackage.setParam("package::unit_name", this.mDetectName);
        paramPackage.setParam("package::detect_name", this.mDetectName);
        IAIMessenger iAIMessenger = this.mMessenger;
        if (iAIMessenger != null) {
            paramPackage.setParam("package:client_messenger", iAIMessenger);
        }
        return configPackageCreateConfigPackage;
    }

    public I createInputSlot() {
        return (I) new i78(this);
    }

    public O createOutputSlot() {
        return (O) new j78(this);
    }

    public int getApiLevel() {
        return 207;
    }

    public com.oplus.aiunit.core.data.a getDetectData() {
        return r1.a(this.mContext, this.mDetectName, getExtras());
    }

    public int getDetectorState() {
        return r1.b(this.mContext, this.mDetectName, getExtras());
    }

    public ExecutorService getExecutor() {
        if (mExecutor == null) {
            synchronized (FrameDetector.class) {
                try {
                    if (mExecutor == null) {
                        mExecutor = Executors.newFixedThreadPool(3);
                    }
                } finally {
                }
            }
        }
        return mExecutor;
    }

    @NonNull
    public Bundle getExtras() {
        Bundle bundleC = p1.c(this.mContext);
        bundleC.putInt("package::unit_api_level", getApiLevel());
        return bundleC;
    }

    public String getName() {
        return this.mDetectName;
    }

    public y7e getParameters() {
        y7e y7eVar = this.mParameters;
        if (y7eVar != null) {
            return y7eVar.clone();
        }
        return null;
    }

    public Bundle getUnstableRunningInfo() {
        return r1.d(this.mContext, this.mDetectName, getExtras());
    }

    public int getUnstableRunningType() {
        return r1.c(this.mContext, this.mDetectName).getInt("ai::key::detect_data_run_type");
    }

    public boolean isSupported() {
        try {
            return r1.e(this.mContext, this.mDetectName, getExtras());
        } catch (Exception e) {
            o1.c(TAG, "isSupported: " + e.getMessage());
            return false;
        }
    }

    public void postProcess(i78 i78Var, j78 j78Var, FramePackage framePackage) {
        o1.a(TAG, "postProcess");
        o1.a(TAG, "postProcess read some data from share memory " + framePackage.readInOutBigDataFromShareMemory());
        framePackage.clearJsonMemory();
        j78Var.setFramePackage(framePackage);
        j78Var.setJsonResult(framePackage.getParamStr(FramePackage.JSON_RESULT_NAME));
        j78Var.setStatistics(framePackage.getParamStr("package::statistics"));
        try {
            j78Var.clearBitmaps();
            Map<Integer, u78> mapD = u78.d(framePackage.getParamStr("package::frame_tag_group"));
            for (int i = 0; i < j78Var.getFrameListSize(); i++) {
                u78 u78Var = mapD.get(Integer.valueOf(i));
                if (u78Var == null) {
                    o1.c(TAG, "invalid frame tag.");
                    return;
                }
                FrameUnit frameUnit = j78Var.getFrameUnit(i);
                if (frameUnit == null) {
                    o1.c(TAG, "invalid src unit after process");
                    return;
                }
                List<u78.a> listC = u78Var.c();
                if (listC.isEmpty()) {
                    FrameUnit frameUnit2 = framePackage.getFrameUnit(u78Var.e().intValue());
                    if (frameUnit2 == null) {
                        o1.c(TAG, "invalid dst unit after process");
                    } else {
                        frameUnit.move(frameUnit2);
                        j78Var.convertBitmap(frameUnit);
                    }
                } else {
                    Iterator<u78.a> it = listC.iterator();
                    while (it.hasNext()) {
                        j78Var.convertBitmap(new FrameUnit(frameUnit, it.next()));
                    }
                }
            }
        } finally {
            i78Var.cleanAutoFrameUnit();
            j78Var.cleanAutoFrameUnit();
        }
    }

    public void preProcess(i78 i78Var, j78 j78Var, FramePackage framePackage) {
        o1.a(TAG, "preProcess");
        framePackage.setParam(FramePackage.JSON_SOURCE_NAME, i78Var.getJsonSource());
        int frameListSize = i78Var.getFrameListSize();
        ArrayList arrayList = new ArrayList();
        o1.a(TAG, "frame list size " + frameListSize);
        int size = 0;
        while (size < frameListSize) {
            FrameUnit frameUnit = i78Var.getFrameUnit(size);
            if (frameUnit != null) {
                if (frameUnit.isFragment() || frameUnit.isFragmentParent()) {
                    FrameUnit frameUnitFindFragmentParent = i78Var.findFragmentParent(frameUnit);
                    List<FrameUnit> listFindFragmentChildList = i78Var.findFragmentChildList(frameUnit);
                    if (frameUnitFindFragmentParent != null && listFindFragmentChildList != null) {
                        u78 u78Var = new u78(Integer.valueOf(framePackage.getFrameUnitList().size()), Integer.valueOf(size), "input", frameUnitFindFragmentParent.getTag());
                        arrayList.add(u78Var);
                        framePackage.setFrameUnit(size, frameUnitFindFragmentParent);
                        int frameSize = 0;
                        for (FrameUnit frameUnit2 : listFindFragmentChildList) {
                            frameUnitFindFragmentParent.setData(frameUnit2.getData(), frameSize);
                            u78Var.a(frameUnit2, frameSize);
                            frameSize += frameUnit2.getFrameSize();
                        }
                        size += listFindFragmentChildList.size() + 1;
                    }
                } else {
                    framePackage.setFrameUnit(size, frameUnit);
                    arrayList.add(new u78(Integer.valueOf(size), Integer.valueOf(size), "input", frameUnit.getTag()));
                    size++;
                }
            }
        }
        int size2 = framePackage.getFrameUnitList().size();
        for (int i = 0; i < j78Var.getFrameListSize(); i++) {
            FrameUnit frameUnit3 = j78Var.getFrameUnit(i);
            if (frameUnit3 == null) {
                o1.c(TAG, "output frame index " + i + " is null.");
                framePackage.setErrorCode(ErrorCode.kErrorParamLengthMismatch);
                return;
            }
            int i2 = size2 + i;
            framePackage.setFrameUnit(i2, frameUnit3);
            arrayList.add(new u78(Integer.valueOf(i2), Integer.valueOf(i), "output", frameUnit3.getTag()));
        }
        framePackage.setParam("package::frame_tag_group", u78.i(arrayList).toString());
        o1.a(TAG, "preProcess move some data to share memory " + framePackage.moveInOutBigDataToShareMemory());
    }

    public ErrorCode process(@NonNull I i, @NonNull O o) {
        y7e y7eVar;
        checkMainThread();
        long jCurrentTimeMillis = System.currentTimeMillis();
        FramePackage framePackage = null;
        try {
            try {
                i.setProcessCallback(this.mIpcCancel);
                if (getConfigPackage() == null || !checkActive().booleanValue()) {
                    o1.f(TAG, "process start first");
                    int iStartDetectInternalWithConfig = startDetectInternalWithConfig(this.mInnerStateCallback);
                    if (iStartDetectInternalWithConfig != ErrorCode.kErrorNone.value()) {
                        ErrorCode errorCodeFind = ErrorCode.find(iStartDetectInternalWithConfig);
                        i.cleanAutoFrameUnit();
                        o.cleanAutoFrameUnit();
                        return errorCodeFind;
                    }
                }
                ErrorCode errorCode = i.getErrorCode();
                if (errorCode != ErrorCode.kErrorNone) {
                    o1.c(TAG, "some error occurs at input slot, with code " + errorCode);
                    i.cleanAutoFrameUnit();
                    o.cleanAutoFrameUnit();
                    return errorCode;
                }
                FramePackage framePackageApplyFramePackage = applyFramePackage();
                if (framePackageApplyFramePackage == null) {
                    ErrorCode errorCode2 = ErrorCode.kErrorNotReady;
                    i.cleanAutoFrameUnit();
                    o.cleanAutoFrameUnit();
                    if (framePackageApplyFramePackage != null) {
                        framePackageApplyFramePackage.clearJsonMemory();
                    }
                    return errorCode2;
                }
                if (framePackageApplyFramePackage.getParamPackage() != null && (y7eVar = this.mParameters) != null) {
                    framePackageApplyFramePackage.mergeParam(y7eVar.applyParam());
                }
                framePackageApplyFramePackage.mergeParam(i.getCustomParam());
                preProcess(i, o, framePackageApplyFramePackage);
                process(framePackageApplyFramePackage);
                postProcess(i, o, framePackageApplyFramePackage);
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                ErrorCode errorCode3 = framePackageApplyFramePackage.getErrorCode();
                o1.f(TAG, "process: errorCode = " + errorCode3 + ", cost time = " + (jCurrentTimeMillis2 - jCurrentTimeMillis) + " ms");
                i.cleanAutoFrameUnit();
                o.cleanAutoFrameUnit();
                framePackageApplyFramePackage.clearJsonMemory();
                return errorCode3;
            } catch (Exception e) {
                o1.c(TAG, "process failed. " + e);
                i.cleanAutoFrameUnit();
                o.cleanAutoFrameUnit();
                if (0 != 0) {
                    framePackage.clearJsonMemory();
                }
                return ErrorCode.UNKNOWN;
            }
        } catch (Throwable th) {
            i.cleanAutoFrameUnit();
            o.cleanAutoFrameUnit();
            if (0 != 0) {
                framePackage.clearJsonMemory();
            }
            throw th;
        }
    }

    public void processAsync(@NonNull final I i, final lze<O> lzeVar) {
        getExecutor().execute(new Runnable(i, lzeVar) { // from class: com.oplus.aiunit.vision.x68
            public final /* synthetic */ i78 j;

            @Override // java.lang.Runnable
            public final void run() {
                FrameDetector.b(this.i, this.j, null);
            }
        });
    }

    @Deprecated
    public yo5 query() {
        return r1.f(this.mContext, this.mDetectName);
    }

    public boolean removeCallback(@NonNull cp5 cp5Var) {
        return this.mStateCallbackList.remove(cp5Var);
    }

    public Boolean removeUnit() {
        return Boolean.valueOf(this.mServiceManager.f(this.mDetectName));
    }

    @Deprecated
    public int setDetectStateCallback(cp5 cp5Var) {
        addCallback(cp5Var);
        return ErrorCode.kErrorNone.value();
    }

    public void setMessenger(IAIMessenger iAIMessenger) {
        this.mMessenger = iAIMessenger;
    }

    public void setParameters(y7e y7eVar) {
        this.mParameters = y7eVar;
    }

    public int start() {
        o1.a(TAG, "start " + this.mDetectName);
        checkMainThread();
        return startDetectInternal(this.mInnerStateCallback);
    }

    public void startDetectAsync(@NonNull cp5 cp5Var) {
        o1.a(TAG, "startDetectAsync " + this.mDetectName);
        addCallback(cp5Var);
        getExecutor().execute(new Runnable() { // from class: com.oplus.aiunit.vision.w68
            @Override // java.lang.Runnable
            public final void run() {
                FrameDetector frameDetector = this.i;
                frameDetector.startDetectInternal(frameDetector.mInnerStateCallback);
            }
        });
    }

    public int stop() {
        checkMainThread();
        return stopInternal();
    }

    public void stopAsync() {
        getExecutor().execute(new Runnable() { // from class: com.oplus.aiunit.vision.a78
            @Override // java.lang.Runnable
            public final void run() {
                this.i.stopInternal();
            }
        });
    }

    @Override // com.oplus.aiunit.vision.l1
    public void process(FramePackage framePackage) {
        ErrorCode errorCode = framePackage.getErrorCode();
        ErrorCode errorCode2 = ErrorCode.kErrorNone;
        if (errorCode != errorCode2) {
            o1.c(TAG, "existing error occurred already," + framePackage.getErrorCode());
            return;
        }
        try {
            this.mProcessCancelling.set(0);
            int iG = this.mServiceManager.g(framePackage, getName());
            if (iG != errorCode2.value()) {
                if (framePackage.getParamInt("ai::key::process_retry") == 1) {
                    o1.f(TAG, "process retry and start because " + iG);
                    int iStartDetectInternalWithConfig = startDetectInternalWithConfig(this.mInnerStateCallback);
                    if (iStartDetectInternalWithConfig != errorCode2.value()) {
                        framePackage.setErrorCode(ErrorCode.find(iStartDetectInternalWithConfig));
                        o1.c(TAG, "process retry but start fail for " + iStartDetectInternalWithConfig);
                        return;
                    }
                    iG = this.mServiceManager.g(framePackage, getName());
                } else {
                    framePackage.setErrorCode(ErrorCode.find(iG));
                }
            }
            o1.a(TAG, "process code = " + iG);
        } catch (Throwable th) {
            o1.c(TAG, "process remote failed. " + th);
            framePackage.setErrorCode(ErrorCode.kErrorRemoteDead);
        }
    }
}
