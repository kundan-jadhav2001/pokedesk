import 'dart:convert';
import 'package:http/http.dart' as http;
import '../models/pokemon.dart';

class PokeApiService {
  // Change this to your server's IP address if running on physical device
  static const String baseUrl = 'http://localhost:8080/api/v1';
  
  Future<Pokemon> searchPokemon(String nameOrId) async {
    try {
      final response = await http.get(
        Uri.parse('$baseUrl/pokemon/${nameOrId.toLowerCase()}'),
      );

      if (response.statusCode == 200) {
        final Map<String, dynamic> data = json.decode(response.body);
        return Pokemon.fromJson(data);
      } else if (response.statusCode == 404) {
        throw PokemonNotFoundException('Pokemon "$nameOrId" not found');
      } else {
        throw Exception('Failed to load Pokemon: ${response.statusCode}');
      }
    } catch (e) {
      if (e is PokemonNotFoundException) {
        rethrow;
      }
      throw Exception('Network error: ${e.toString()}');
    }
  }

  Future<String> getCacheStats() async {
    try {
      final response = await http.get(
        Uri.parse('$baseUrl/pokemon/cache/stats'),
      );

      if (response.statusCode == 200) {
        return response.body;
      } else {
        return 'Failed to fetch cache stats';
      }
    } catch (e) {
      return 'Error: ${e.toString()}';
    }
  }
}

class PokemonNotFoundException implements Exception {
  final String message;
  PokemonNotFoundException(this.message);

  @override
  String toString() => message;
}
