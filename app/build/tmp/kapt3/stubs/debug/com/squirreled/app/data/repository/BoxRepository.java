package com.squirreled.app.data.repository;

@kotlin.Metadata(mv = {1, 9, 0}, k = 1, xi = 48, d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\b\u0003\u0018\u00002\u00020\u0001B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\tJ\u0012\u0010\n\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\f0\u000bJ\u0016\u0010\r\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\tJ\u0016\u0010\u000e\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0086@\u00a2\u0006\u0002\u0010\tR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2 = {"Lcom/squirreled/app/data/repository/BoxRepository;", "", "boxDao", "Lcom/squirreled/app/data/dao/BoxDao;", "(Lcom/squirreled/app/data/dao/BoxDao;)V", "deleteBox", "", "box", "Lcom/squirreled/app/domain/model/Box;", "(Lcom/squirreled/app/domain/model/Box;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllBoxes", "Lkotlinx/coroutines/flow/Flow;", "", "insertBox", "updateBox", "app_debug"})
public final class BoxRepository {
    @org.jetbrains.annotations.NotNull()
    private final com.squirreled.app.data.dao.BoxDao boxDao = null;
    
    public BoxRepository(@org.jetbrains.annotations.NotNull()
    com.squirreled.app.data.dao.BoxDao boxDao) {
        super();
    }
    
    @org.jetbrains.annotations.NotNull()
    public final kotlinx.coroutines.flow.Flow<java.util.List<com.squirreled.app.domain.model.Box>> getAllBoxes() {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object insertBox(@org.jetbrains.annotations.NotNull()
    com.squirreled.app.domain.model.Box box, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object updateBox(@org.jetbrains.annotations.NotNull()
    com.squirreled.app.domain.model.Box box, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
    
    @org.jetbrains.annotations.Nullable()
    public final java.lang.Object deleteBox(@org.jetbrains.annotations.NotNull()
    com.squirreled.app.domain.model.Box box, @org.jetbrains.annotations.NotNull()
    kotlin.coroutines.Continuation<? super kotlin.Unit> $completion) {
        return null;
    }
}