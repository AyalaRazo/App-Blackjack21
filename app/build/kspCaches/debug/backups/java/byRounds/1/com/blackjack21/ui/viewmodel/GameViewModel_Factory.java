package com.blackjack21.ui.viewmodel;

import com.blackjack21.data.SettingsRepository;
import com.blackjack21.data.repository.GameRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.annotation.processing.Generated;
import javax.inject.Provider;

@ScopeMetadata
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
public final class GameViewModel_Factory implements Factory<GameViewModel> {
  private final Provider<GameRepository> gameRepositoryProvider;

  private final Provider<SettingsRepository> settingsRepositoryProvider;

  public GameViewModel_Factory(Provider<GameRepository> gameRepositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    this.gameRepositoryProvider = gameRepositoryProvider;
    this.settingsRepositoryProvider = settingsRepositoryProvider;
  }

  @Override
  public GameViewModel get() {
    return newInstance(gameRepositoryProvider.get(), settingsRepositoryProvider.get());
  }

  public static GameViewModel_Factory create(Provider<GameRepository> gameRepositoryProvider,
      Provider<SettingsRepository> settingsRepositoryProvider) {
    return new GameViewModel_Factory(gameRepositoryProvider, settingsRepositoryProvider);
  }

  public static GameViewModel newInstance(GameRepository gameRepository,
      SettingsRepository settingsRepository) {
    return new GameViewModel(gameRepository, settingsRepository);
  }
}
