// bascule sur la base locatech_mongo
db = db.getSiblingDB("locatech_mongo");

// création de l’utilisateur avec les bons droits
db.createUser({
  user: "appuser",
  pwd: "apppassword",
  roles: [{ role: "readWrite", db: "locatech_mongo" }]
});

// // insertion du jeu d’essai
// db.getCollection("equipment_history").insertMany([
//   {
//     modificationDate: ISODate("2023-07-01T12:00:00Z"),
//     description: "Maintenance préventive",
//     equipmentId: 1
//   },
//   {
//     modificationDate: ISODate("2023-08-01T15:30:00Z"),
//     description: "Changement batterie",
//     equipmentId: 2
//   },
//   {
//     modificationDate: ISODate("2023-10-10T11:00:00Z"),
//     description: "Mise à jour firmware",
//     equipmentId: 6
//   }
// ]);
