import 'package:flutter/material.dart';
import '../models/pokemon.dart';
import '../services/pokeapi_service.dart';

class PokemonProvider with ChangeNotifier {
  final PokeApiService _apiService = PokeApiService();
  
  Pokemon? _currentPokemon;
  bool _isLoading = false;
  String? _error;
  List<String> _searchHistory = [];

  Pokemon? get currentPokemon => _currentPokemon;
  bool get isLoading => _isLoading;
  String? get error => _error;
  List<String> get searchHistory => _searchHistory;

  Future<void> searchPokemon(String nameOrId) async {
    if (nameOrId.trim().isEmpty) {
      _error = 'Please enter a Pokemon name or ID';
      notifyListeners();
      return;
    }

    _isLoading = true;
    _error = null;
    notifyListeners();

    try {
      _currentPokemon = await _apiService.searchPokemon(nameOrId);
      
      // Add to search history
      if (!_searchHistory.contains(nameOrId.toLowerCase())) {
        _searchHistory.insert(0, nameOrId.toLowerCase());
        if (_searchHistory.length > 10) {
          _searchHistory.removeLast();
        }
      }
      
      _error = null;
    } catch (e) {
      _error = e.toString();
      _currentPokemon = null;
    } finally {
      _isLoading = false;
      notifyListeners();
    }
  }

  void clearError() {
    _error = null;
    notifyListeners();
  }

  void clearCurrentPokemon() {
    _currentPokemon = null;
    notifyListeners();
  }
}
