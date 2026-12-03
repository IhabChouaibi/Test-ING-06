# Plan de déploiement — AmbuLink ING-06

**Iheb Chouaibi · API Spring Boot de gestion des cliniques · PostgreSQL**

## Environnements

En local, Docker Compose lance l’API et PostgreSQL avec des données fictives. Seule l’API est accessible depuis la machine hôte et un volume conserve les données. En préproduction, la CI construit une image versionnée et valide le CRUD, les sondes et les migrations sur une base isolée. En production, déployer la même image sur Kubernetes derrière un ingress HTTPS, avec PostgreSQL managé sur un réseau privé et des identifiants fournis par un gestionnaire de secrets. Prévoir des migrations compatibles avec la version précédente pour permettre un retour arrière.

## Mise à l’échelle

Démarrer avec deux réplicas de l’API et régler le HPA d’après les tests de charge. Borner le pool JDBC par réplique pour rester sous la capacité de PostgreSQL. Pour la future plateforme de flotte, 500 ambulances transmettant un état toutes les 10 secondes représenteraient 50 événements par seconde. Tester aussi un pic de reconnexion à 150 événements par seconde et mesurer la latence p95.

## Supervision

Utiliser les sondes Actuator pour vérifier que le processus répond et que l’API accède à PostgreSQL avant de recevoir du trafic. Suivre dans Prometheus et Grafana le débit, la latence p95, le taux d’erreurs 5xx, les connexions PostgreSQL et l’espace disque. Fixer les seuils d’alerte après les tests de charge et exclure les données sensibles des journaux.

## Sauvegardes et reprise

Sauvegarder PostgreSQL chaque jour et archiver en continu les journaux WAL pour permettre une restauration à un instant précis. Conserver les sauvegardes chiffrées pendant 30 jours. Chaque mois, restaurer une sauvegarde sur une instance isolée, vérifier les données et tester le CRUD. Valider lors de ces exercices les objectifs de perte maximale de 15 minutes (RPO) et de reprise en moins d’une heure (RTO).