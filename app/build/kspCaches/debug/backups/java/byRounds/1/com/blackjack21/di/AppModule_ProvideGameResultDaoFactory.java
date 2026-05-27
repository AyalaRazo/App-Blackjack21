package com.blackjack21.di;

import com.blackjack21.data.dao.GameResultDao;
import com.blackjack21.data.database.BlackjackDatabase;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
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
public final class AppModule_ProvideGameResultDaoFactory implements Factory<GameResultDao> {
  private final Provider<BlackjackDatabase> dbProvider;

  public AppModule_ProvideGameResultDaoFactory(Provider<BlackjackDatabase> dbProvider) {
    this.dbProvider = dbProvider;
  }

  @Override
  public GameResultDao get() {
    return provideGameResultDao(dbProvider.get());
  }

  public static AppModule_ProvideGameResultDaoFactory create(
      Provider<BlackjackDatabase> dbProvider) {
    return new AppModule_ProvideGameResultDaoFactory(dbProvider);
  }

  public static GameResultDao provideGameResultDao(BlackjackDatabase db) {
    return Preconditions.checkNotNullFromProvides(AppModule.INSTANCE.provideGameResultDao(db));
  }
}
