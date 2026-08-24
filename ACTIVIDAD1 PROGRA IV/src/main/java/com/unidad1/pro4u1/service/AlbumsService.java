package com.unidad1.pro4u1.service;

import com.unidad1.pro4u1.domain.Albums;
import java.util.ArrayList;
import java.util.List;
import org.springframework.stereotype.Service;

@Service
public class AlbumsService {
    
    public List<Albums> buscarAlbums(){
        
        List<Albums> miMusica = new ArrayList<>();
        
        miMusica.add(new Albums("÷ (Divide)",
        "Tercer álbum de estudio de Ed Sheeran, con éxitos como \"Shape of You\" y \"Castle on the Hill\".",
        "https://upload.wikimedia.org/wikipedia/en/4/45/Divide_cover.png"));
        
        miMusica.add(new Albums("Sin Bandera",
        "Álbum debut del dúo pop mexicano-argentino Sin Bandera, con el sencillo \"Entra en Mi Vida\".",
        "https://upload.wikimedia.org/wikipedia/en/5/57/Sin_Bandera.jpg"));
        
        miMusica.add(new Albums("24K Magic",
        "Tercer álbum de estudio de Bruno Mars, con influencias funk y R&B de los 90, incluyendo el sencillo \"That's What I Like\".",
        "https://upload.wikimedia.org/wikipedia/en/thumb/2/2b/Bruno_Mars_-_24K_Magic_%28Official_Album_Cover%29.png/500px-Bruno_Mars_-_24K_Magic_%28Official_Album_Cover%29.png"));
        
        miMusica.add(new Albums("Peligro",
        "Cuarto álbum de estudio de Reik, con un sonido más electrónico y experimental que sus producciones anteriores.",
        "https://upload.wikimedia.org/wikipedia/en/thumb/9/91/Peligro_Album_Cover.jpg/500px-Peligro_Album_Cover.jpg"));
        
        miMusica.add(new Albums("Random Access Memories",
        "Cuarto álbum de estudio de Daft Punk, ganador del Grammy al Álbum del Año, con el sencillo \"Get Lucky\".",
        "https://upload.wikimedia.org/wikipedia/en/thumb/2/26/Daft_Punk_-_Random_Access_Memories.png/500px-Daft_Punk_-_Random_Access_Memories.png"));
        
        miMusica.add(new Albums("True",
        "Álbum debut de estudio del DJ y productor sueco Avicii, con el éxito mundial \"Wake Me Up\".",
        "https://upload.wikimedia.org/wikipedia/en/thumb/e/e5/Avicii_-_True_%28Album%29.png/500px-Avicii_-_True_%28Album%29.png"));
        
        miMusica.add(new Albums("Un Verano Sin Ti",
        "Tercer álbum de estudio de Bad Bunny, ganador del Grammy al Mejor Álbum de Música Urbana.",
        "https://upload.wikimedia.org/wikipedia/en/6/60/Bad_Bunny_-_Un_Verano_Sin_Ti.png"));
        
        miMusica.add(new Albums("El Comienzo",
        "Álbum debut de Grupo Frontera, que incluye \"un x100to\" junto a Bad Bunny.",
        "https://upload.wikimedia.org/wikipedia/en/thumb/8/80/Grupo_Frontera_-_El_Comienzo.png/500px-Grupo_Frontera_-_El_Comienzo.png"));
        
        return miMusica;
    }
    
}