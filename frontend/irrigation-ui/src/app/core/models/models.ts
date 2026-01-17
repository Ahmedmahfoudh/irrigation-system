/**
 * Capteur model
 */
export interface Capteur {
    id?: number;
    type: TypeCapteur;
    localisation: string;
    etat: EtatCapteur;
    dateInstallation?: Date | string;
}

export enum TypeCapteur {
    HUMIDITE = 'HUMIDITE',
    TEMPERATURE = 'TEMPERATURE'
}

export enum EtatCapteur {
    ACTIF = 'ACTIF',
    INACTIF = 'INACTIF',
    EN_PANNE = 'EN_PANNE'
}

/**
 * Mesure model
 */
export interface Mesure {
    id?: number;
    capteurId: number;
    valeur: number;
    unite: string;
    dateMesure?: Date | string;
}

/**
 * Parcelle model
 */
export interface Parcelle {
    id?: number;
    nom: string;
    superficie: number;
    seuilHumiditMin: number;
    seuilHumiditMax: number;
    capteurId?: number;
}

/**
 * ActionIrrigation model
 */
export interface ActionIrrigation {
    id?: number;
    parcelleId: number;
    dateDebut?: Date | string;
    duree: number;
    volumeEau: number;
    statut: StatutAction;
    humidityValue?: number;
}

export enum StatutAction {
    EN_COURS = 'EN_COURS',
    TERMINEE = 'TERMINEE',
    ANNULEE = 'ANNULEE'
}
