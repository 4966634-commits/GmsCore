package com.coloros.sceneservice.manager;

/* loaded from: classes9.dex */
public abstract class SceneObjectFactory {
    private static SceneObjectFactory mSceneObjectFactory;

    public static SceneObjectFactory getObjectFactory() {
        return mSceneObjectFactory;
    }

    public static void setObjectFactory(SceneObjectFactory sceneObjectFactory) {
        mSceneObjectFactory = sceneObjectFactory;
    }

    public BaseSceneClientProcessor createSceneProcessor(SceneInfo sceneInfo) {
        BaseSceneClientProcessor baseSceneClientProcessor = new BaseSceneClientProcessor();
        baseSceneClientProcessor.setSceneId(sceneInfo.getSceneId());
        return baseSceneClientProcessor;
    }

    public abstract BaseSceneService createService(int i, String str);

    public abstract void leakCanaryWatch(Object obj);
}
