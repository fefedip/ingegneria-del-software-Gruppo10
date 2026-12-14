/**
 * @file PersistenzaSerializzata.java
 * @brief Implementazione della persistenza che salva e rilegge l'archivio su file tramite serializzazione Java.
 * @author commenti Doxygen: Luca Fruncillo
 * @author implementazione: Luca Fruncillo
 */

package it.unisa.gruppo10.persistenza;

import it.unisa.gruppo10.modello.Archivio;

import java.io.BufferedInputStream;
import java.io.BufferedOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

/**
 * @brief Salva l'archivio in un file con la serializzazione di Java.
 *
 *        Scrive l'oggetto Archivio intero con ObjectOutputStream e lo rilegge
 *        con
 *        ObjectInputStream: in un solo file finiscono tutti i dati e i
 *        collegamenti
 *        tra prenotazioni, aule e docenti, senza scrivere codice per ogni
 *        campo.
 *        Il file non si legge con un editor, ma nessun requisito lo chiede.
 *
 *        Le classi salvate implementano Serializable e hanno un
 *        serialVersionUID
 *        fisso, così i file salvati restano leggibili dopo una ricompilazione.
 *
 * @invariant file non è null.
 */
public class PersistenzaSerializzata implements PersistenzaArchivio {

    /** Il file in cui si salva l'archivio. */
    private final File file;

    /**
     * @brief Crea la persistenza collegata a un file.
     * 
     * @param[in] file il file dell'archivio; può non esistere ancora.
     * 
     * @pre file non è null.
     * 
     * @post la persistenza rispetta l'invariante ed è collegata al file ricevuto.
     */
    public PersistenzaSerializzata(File file) {

        this.file = file;

    }

    /**
     * @brief Dice se il file dell'archivio esiste.
     * 
     * @return true se il file esiste, false altrimenti.
     */
    @Override
    public boolean esiste() {

        return file.exists() && file.isFile();

    }

    /**
     * @brief Legge l'archivio dal file.
     * 
     * @return l'archivio letto dal file, con tutti i collegamenti tra i dati.
     * 
     * @pre il file esiste.
     * 
     * @throws ArchivioCorrottoException se il file non si riesce a leggere o non
     *                                   contiene un Archivio valido; la causa
     *                                   originale è nell'eccezione.
     */
    @Override
    public Archivio carica() throws ArchivioCorrottoException {

        Archivio a = null;

        try (FileInputStream fis = new FileInputStream(file);
                BufferedInputStream bis = new BufferedInputStream(fis);
                ObjectInputStream ois = new ObjectInputStream(bis)) {

            a = (Archivio) ois.readObject();

            if (a == null) {
                throw new ArchivioCorrottoException("Il file non contiene un archivio valido.", null);
            }

        } catch (IOException | ClassNotFoundException | ClassCastException ex) {
            throw new ArchivioCorrottoException("Impossibile leggere l'archivio dal file: " + file.getName(), ex);
        }

        return a;
    }

    /**
     * @brief Scrive l'archivio nel file.
     * 
     * @param[in] archivio l'archivio da salvare.
     * 
     * @pre archivio non è null.
     * 
     * @post il file contiene l'archivio salvato.
     * 
     * @throws IOException se la scrittura non riesce, l'archivio in memoria non
     *                     cambia.
     */
    @Override
    public void salva(Archivio archivio) throws IOException {

        File parent = file.getParentFile();

        if ((parent != null) && (!parent.exists())) {
            parent.mkdirs();
        }

        try (FileOutputStream fos = new FileOutputStream(file);
                BufferedOutputStream bos = new BufferedOutputStream(fos);
                ObjectOutputStream oos = new ObjectOutputStream(bos)) {
            oos.writeObject(archivio);
        }

    }
}