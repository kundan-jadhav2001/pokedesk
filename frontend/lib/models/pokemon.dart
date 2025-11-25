class Pokemon {
  final int id;
  final String name;
  final int height;
  final int weight;
  final int? baseExperience;
  final String? description;
  final String? habitat;
  final String? generation;
  final bool isLegendary;
  final bool isMythical;
  final int? captureRate;
  final Sprites sprites;
  final List<PokemonType> types;
  final List<Ability> abilities;
  final List<Stat> stats;
  final bool fromCache;

  Pokemon({
    required this.id,
    required this.name,
    required this.height,
    required this.weight,
    this.baseExperience,
    this.description,
    this.habitat,
    this.generation,
    this.isLegendary = false,
    this.isMythical = false,
    this.captureRate,
    required this.sprites,
    required this.types,
    required this.abilities,
    required this.stats,
    this.fromCache = false,
  });

  factory Pokemon.fromJson(Map<String, dynamic> json) {
    return Pokemon(
      id: json['id'] ?? 0,
      name: json['name'] ?? '',
      height: json['height'] ?? 0,
      weight: json['weight'] ?? 0,
      baseExperience: json['baseExperience'],
      description: json['description'],
      habitat: json['habitat'],
      generation: json['generation'],
      isLegendary: json['isLegendary'] ?? false,
      isMythical: json['isMythical'] ?? false,
      captureRate: json['captureRate'],
      sprites: Sprites.fromJson(json['sprites'] ?? {}),
      types: (json['types'] as List<dynamic>?)
              ?.map((t) => PokemonType.fromJson(t))
              .toList() ??
          [],
      abilities: (json['abilities'] as List<dynamic>?)
              ?.map((a) => Ability.fromJson(a))
              .toList() ??
          [],
      stats: (json['stats'] as List<dynamic>?)
              ?.map((s) => Stat.fromJson(s))
              .toList() ??
          [],
      fromCache: json['fromCache'] ?? false,
    );
  }

  String get displayName =>
      name.split('-').map((word) => _capitalize(word)).join(' ');

  String _capitalize(String s) =>
      s.isEmpty ? s : s[0].toUpperCase() + s.substring(1);

  String get weightInKg => (weight / 10).toStringAsFixed(1);
  String get heightInM => (height / 10).toStringAsFixed(1);
}

class Sprites {
  final String? frontDefault;
  final String? frontShiny;
  final String? officialArtwork;

  Sprites({
    this.frontDefault,
    this.frontShiny,
    this.officialArtwork,
  });

  factory Sprites.fromJson(Map<String, dynamic> json) {
    String? artwork;
    if (json['other'] != null && json['other']['official-artwork'] != null) {
      artwork = json['other']['official-artwork']['front_default'];
    }

    return Sprites(
      frontDefault: json['front_default'],
      frontShiny: json['front_shiny'],
      officialArtwork: artwork,
    );
  }

  String? get bestImage => officialArtwork ?? frontDefault ?? frontShiny;
}

class PokemonType {
  final int slot;
  final String name;

  PokemonType({required this.slot, required this.name});

  factory PokemonType.fromJson(Map<String, dynamic> json) {
    return PokemonType(
      slot: json['slot'] ?? 0,
      name: json['type']?['name'] ?? '',
    );
  }
}

class Ability {
  final String name;
  final bool isHidden;

  Ability({required this.name, this.isHidden = false});

  factory Ability.fromJson(Map<String, dynamic> json) {
    return Ability(
      name: json['ability']?['name'] ?? '',
      isHidden: json['is_hidden'] ?? false,
    );
  }

  String get displayName =>
      name.split('-').map((word) => _capitalize(word)).join(' ');

  String _capitalize(String s) =>
      s.isEmpty ? s : s[0].toUpperCase() + s.substring(1);
}

class Stat {
  final String name;
  final int baseStat;
  final int effort;

  Stat({
    required this.name,
    required this.baseStat,
    this.effort = 0,
  });

  factory Stat.fromJson(Map<String, dynamic> json) {
    return Stat(
      name: json['stat']?['name'] ?? '',
      baseStat: json['base_stat'] ?? 0,
      effort: json['effort'] ?? 0,
    );
  }

  String get displayName {
    switch (name) {
      case 'hp':
        return 'HP';
      case 'attack':
        return 'Attack';
      case 'defense':
        return 'Defense';
      case 'special-attack':
        return 'Sp. Atk';
      case 'special-defense':
        return 'Sp. Def';
      case 'speed':
        return 'Speed';
      default:
        return name;
    }
  }
}
