# TP21 - Microservices avec WebClient Réactif

```
   ██████╗ ███████╗ █████╗  ██████╗████████╗██╗██╗   ██╗███████╗
   ██╔══██╗██╔════╝██╔══██╗██╔════╝╚══██╔══╝██║██║   ██║██╔════╝
   ██████╔╝█████╗  ███████║██║        ██║   ██║██║   ██║█████╗  
   ██╔══██╗██╔══╝  ██╔══██║██║        ██║   ██║╚██╗ ██╔╝██╔══╝  
   ██║  ██║███████╗██║  ██║╚██████╗   ██║   ██║ ╚████╔╝ ███████╗
   ╚═╝  ╚═╝╚══════╝╚═╝  ╚═╝ ╚═════╝   ╚═╝   ╚═╝  ╚═══╝  ╚══════╝
                    Spring WebFlux + WebClient
```

---

## 🆚 OpenFeign vs WebClient

| Caractéristique | OpenFeign (TP20) | WebClient (TP21) |
|-----------------|------------------|------------------|
| Paradigme | Bloquant/Synchrone | Non-bloquant/Réactif |
| Thread model | 1 thread/requête | Event Loop |
| Scalabilité | Moyenne | Très haute |
| Cas d'usage | CRUD classique | Haute concurrence |
| Types retour | `List<T>` | `Flux<T>`, `Mono<T>` |

## 🔄 Code Comparaison

### Avant (OpenFeign)
```java
@FeignClient(name = "SERVICE-CLIENT")
public interface ClientService {
    @GetMapping("/clients/{id}")
    Client findById(@PathVariable Long id);  // Bloquant
}
```

### Après (WebClient)
```java
@Service
public class ClientService {
    public Mono<Client> findById(Long id) {  // Non-bloquant
        return webClient.get()
            .uri("/clients/{id}", id)
            .retrieve()
            .bodyToMono(Client.class);
    }
}
```

## 📊 Performance

```
Concurrent Users: 1000
───────────────────────────────────────────
OpenFeign:  200 req/s │████████░░░░░░░░░░░░│
WebClient:  800 req/s │████████████████████│
───────────────────────────────────────────
Memory Usage:
OpenFeign:  512 MB    │████████████████░░░░│
WebClient:  256 MB    │████████░░░░░░░░░░░░│
```

## 🏗️ Architecture

Mêmes composants que TP20, mais avec WebClient pour la communication:

```
service-voiture/
└── services/
    └── ClientService.java    # WebClient au lieu de Feign
```

## 🚀 Lancement

```bash
# Ordre identique à TP20
# 1. Eureka → 2. Services → 3. Gateway
```

## 📸 Démonstration

![Reactive Streams](img.png)
![Non-blocking](img_1.png)
![Performance](img_2.png)

---
*TP21 - Programmation Réactive avec Spring WebFlux*
