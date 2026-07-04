import {environment} from '../../../environments/environment';
import {Observable} from 'rxjs';
import {Injectable} from '@angular/core';
import {HttpClient} from '@angular/common/http';

@Injectable({
  providedIn: 'root'
})
export class ImageService {
  constructor(private readonly http: HttpClient) {}

  /**
   * Récupère l'image d'un équipement :
   * - Si un modèle possède une image, elle est servie à /images/{modelFilename}
   * - Sinon, retourne l'image par défaut : /images/{categoryDefaultFilename}
   */
  getEquipmentImageBlob(filename: string): Observable<Blob> {
    return this.http.get(`${environment.apiUrl}/upload/images/${filename}`, {
      responseType: 'blob'
    });
  }

  /**
   * Récupère un Blob depuis un nom de fichier donné.
   */
  getImageBlob(filename: string): Observable<Blob> {
    const url = `${environment.apiUrl}/upload/images/${filename}`;
    return this.http.get(url, { responseType: 'blob' });
  }
}
