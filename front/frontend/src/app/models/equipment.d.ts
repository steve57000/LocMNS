export interface EquipmentDto {
  equipmentId:      number;
  name:             string;
  description:      string;
  warrantyExpiry:   string;       // format ISO string
  purchaseDate:     string;       // format ISO string

  equipmentModelId: number;
  brand:            string;       // ajouté pour la marque
  modelReference:   string;
  imageUri:         string;       // URL de l’image principale (équipement → catégorie → placeholder)

  locationId:       number;
  locationSite:     string;

  categoryId:       number;
  categoryName:     string;
  categoryIconUri:  string;       // petite icône de la catégorie

  statusIssueId:    number | null;
}
