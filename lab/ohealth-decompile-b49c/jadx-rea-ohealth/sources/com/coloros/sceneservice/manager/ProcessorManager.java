package com.coloros.sceneservice.manager;

import com.coloros.sceneservice.utils.LogUtils;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes9.dex */
public class ProcessorManager {
    private static final String TAG = "ProcessorManager";
    private ConcurrentHashMap<Integer, BaseSceneClientProcessor> mCacheProcessor;
    private final Object mProcessorLock;

    public static class ProcessorManagerFactory {
        private static ProcessorManager sInstance = new ProcessorManager();

        private ProcessorManagerFactory() {
        }
    }

    public static ProcessorManager getInstance() {
        return ProcessorManagerFactory.sInstance;
    }

    private BaseSceneClientProcessor getProcessor(SceneInfo sceneInfo) {
        BaseSceneClientProcessor baseSceneClientProcessorCreateSceneProcessor;
        if (sceneInfo == null) {
            return null;
        }
        synchronized (this.mProcessorLock) {
            try {
                baseSceneClientProcessorCreateSceneProcessor = this.mCacheProcessor.get(Integer.valueOf(sceneInfo.getSceneId()));
                if (baseSceneClientProcessorCreateSceneProcessor == null && (baseSceneClientProcessorCreateSceneProcessor = SceneObjectFactory.getObjectFactory().createSceneProcessor(sceneInfo)) != null) {
                    this.mCacheProcessor.put(Integer.valueOf(sceneInfo.getSceneId()), baseSceneClientProcessorCreateSceneProcessor);
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return baseSceneClientProcessorCreateSceneProcessor;
    }

    public void destroyProcessor(int i) {
        BaseSceneClientProcessor baseSceneClientProcessorRemove = this.mCacheProcessor.remove(Integer.valueOf(i));
        if (baseSceneClientProcessorRemove != null) {
            baseSceneClientProcessorRemove.destroy();
            SceneObjectFactory.getObjectFactory().leakCanaryWatch(baseSceneClientProcessorRemove);
            LogUtils.d(TAG, "destroyPrsocessor id =" + i);
        }
    }

    public void logInfo() {
        LogUtils.d(TAG, "mCacheProcessor:" + this.mCacheProcessor);
    }

    public void submitSceneTask(SceneInfo sceneInfo) {
        if (sceneInfo == null) {
            LogUtils.w(TAG, "submitSceneTask info is null");
            return;
        }
        BaseSceneClientProcessor processor = getProcessor(sceneInfo);
        synchronized (this.mProcessorLock) {
            if (processor != null) {
                try {
                    processor.handleBundle(sceneInfo.getPolicyData());
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private ProcessorManager() {
        this.mProcessorLock = new Object();
        this.mCacheProcessor = new ConcurrentHashMap<>();
    }

    public BaseSceneClientProcessor getProcessor(int i) {
        return this.mCacheProcessor.get(Integer.valueOf(i));
    }
}
