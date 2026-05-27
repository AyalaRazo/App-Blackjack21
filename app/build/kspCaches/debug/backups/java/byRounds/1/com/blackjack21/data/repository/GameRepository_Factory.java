package com.blackjack21.data.repository;

import com.blackjack21.data.dao.GameResultDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata("javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
@Generated(
    value = "dagger.internal.codegen.ComponentProcessor",
    comments = "https://dagger.dev"
)
@SuppressWarnings({
    "unchecked",
    "rawtypes",
    "KotlinInternal",
    "KotlinInternalInJava",
    "cast"
})
public final class GameRepository_Factory implements Factory<GameRepository> {
  private final Provider<GameResultDao> daoProvider;

  public GameRepository_Factory(Provider<GameResultDao> daoProvider) {
    this.daoProvider = daoProvider;
  }

  @Override
  public GameRepository get() {
    return newInstance(daoProvider.get());
  }

  public static GameRepository_Factory create(Provider<GameResultDao> daoProvider) {
    return new GameRepository_Factory(daoProvider);
  }

  public static GameRepository newInstance(GameResultDao dao) {
    return new GameRepository(dao);
  }
}
