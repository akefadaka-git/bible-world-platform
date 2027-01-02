package et.bibleworld.app.ui

import android.content.ContentValues
import android.content.Intent
import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Paint
import android.graphics.Typeface
import android.os.Build
import android.provider.MediaStore
import android.widget.Toast
import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.foundation.verticalScroll
import androidx.compose.material3.Button
import androidx.compose.material3.Card
import androidx.compose.material3.CardDefaults
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.OutlinedButton
import androidx.compose.material3.OutlinedTextField
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.platform.testTag
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.style.TextAlign
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import et.bibleworld.app.domain.ScriptureSearchIndex
import et.bibleworld.app.ui.theme.WorldTeal

private data class ReaderBook(val id:String,val en:String,val am:String,val chapters:Int,val testament:String)
private val readerBooks = listOf(
ReaderBook("gen","Genesis","ዘፍጥረት",50,"OT"),ReaderBook("exo","Exodus","ዘጸአት",40,"OT"),ReaderBook("lev","Leviticus","ዘሌዋውያን",27,"OT"),ReaderBook("num","Numbers","ዘኍልቍ",36,"OT"),ReaderBook("deu","Deuteronomy","ዘዳግም",34,"OT"),ReaderBook("jos","Joshua","ኢያሱ",24,"OT"),ReaderBook("jdg","Judges","መሳፍንት",21,"OT"),ReaderBook("rut","Ruth","ሩት",4,"OT"),ReaderBook("1sa","1 Samuel","1 ሳሙኤል",31,"OT"),ReaderBook("2sa","2 Samuel","2 ሳሙኤል",24,"OT"),ReaderBook("1ki","1 Kings","1 ነገሥት",22,"OT"),ReaderBook("2ki","2 Kings","2 ነገሥት",25,"OT"),ReaderBook("1ch","1 Chronicles","1 ዜና መዋዕል",29,"OT"),ReaderBook("2ch","2 Chronicles","2 ዜና መዋዕል",36,"OT"),ReaderBook("ezr","Ezra","ዕዝራ",10,"OT"),ReaderBook("neh","Nehemiah","ነህምያ",13,"OT"),ReaderBook("est","Esther","አስቴር",10,"OT"),ReaderBook("job","Job","ኢዮብ",42,"OT"),ReaderBook("psa","Psalms","መዝሙረ ዳዊት",150,"OT"),ReaderBook("pro","Proverbs","ምሳሌ",31,"OT"),ReaderBook("ecc","Ecclesiastes","መክብብ",12,"OT"),ReaderBook("sng","Song of Solomon","መኃልየ መኃልይ",8,"OT"),ReaderBook("isa","Isaiah","ኢሳይያስ",66,"OT"),ReaderBook("jer","Jeremiah","ኤርምያስ",52,"OT"),ReaderBook("lam","Lamentations","ሰቆቃወ ኤርምያስ",5,"OT"),ReaderBook("ezk","Ezekiel","ሕዝቅኤል",48,"OT"),ReaderBook("dan","Daniel","ዳንኤል",12,"OT"),ReaderBook("hos","Hosea","ሆሴዕ",14,"OT"),ReaderBook("joe","Joel","ኢዩኤል",3,"OT"),ReaderBook("amo","Amos","አሞጽ",9,"OT"),ReaderBook("oba","Obadiah","አብድዩ",1,"OT"),ReaderBook("jon","Jonah","ዮናስ",4,"OT"),ReaderBook("mic","Micah","ሚክያስ",7,"OT"),ReaderBook("nah","Nahum","ናሆም",3,"OT"),ReaderBook("hab","Habakkuk","ዕንባቆም",3,"OT"),ReaderBook("zep","Zephaniah","ሶፎንያስ",3,"OT"),ReaderBook("hag","Haggai","ሐጌ",2,"OT"),ReaderBook("zec","Zechariah","ዘካርያስ",14,"OT"),ReaderBook("mal","Malachi","ሚልክያስ",4,"OT"),
ReaderBook("mat","Matthew","ማቴዎስ",28,"NT"),ReaderBook("mrk","Mark","ማርቆስ",16,"NT"),ReaderBook("luk","Luke","ሉቃስ",24,"NT"),ReaderBook("jhn","John","ዮሐንስ",21,"NT"),ReaderBook("act","Acts","የሐዋርያት ሥራ",28,"NT"),ReaderBook("rom","Romans","ሮሜ",16,"NT"),ReaderBook("1co","1 Corinthians","1 ቆሮንቶስ",16,"NT"),ReaderBook("2co","2 Corinthians","2 ቆሮንቶስ",13,"NT"),ReaderBook("gal","Galatians","ገላትያ",6,"NT"),ReaderBook("eph","Ephesians","ኤፌሶን",6,"NT"),ReaderBook("php","Philippians","ፊልጵስዩስ",4,"NT"),ReaderBook("col","Colossians","ቆላስይስ",4,"NT"),ReaderBook("1th","1 Thessalonians","1 ተሰሎንቄ",5,"NT"),ReaderBook("2th","2 Thessalonians","2 ተሰሎንቄ",3,"NT"),ReaderBook("1ti","1 Timothy","1 ጢሞቴዎስ",6,"NT"),ReaderBook("2ti","2 Timothy","2 ጢሞቴዎስ",4,"NT"),ReaderBook("tit","Titus","ቲቶ",3,"NT"),ReaderBook("phm","Philemon","ፊልሞና",1,"NT"),ReaderBook("heb","Hebrews","ዕብራውያን",13,"NT"),ReaderBook("jas","James","ያዕቆብ",5,"NT"),ReaderBook("1pe","1 Peter","1 ጴጥሮስ",5,"NT"),ReaderBook("2pe","2 Peter","2 ጴጥሮስ",3,"NT"),ReaderBook("1jn","1 John","1 ዮሐንስ",5,"NT"),ReaderBook("2jn","2 John","2 ዮሐንስ",1,"NT"),ReaderBook("3jn","3 John","3 ዮሐንስ",1,"NT"),ReaderBook("jud","Jude","ይሁዳ",1,"NT"),ReaderBook("rev","Revelation","ራእይ",22,"NT")
)

@Composable
fun BibleReaderScreen(am:Boolean,startTab:String="READ",openSearch:Boolean=false,scriptureIndex:ScriptureSearchIndex?=null,scriptureEditionLabel:String?=null) {
    val context= LocalContext.current
    val prefs= remember { context.getSharedPreferences("bible_world_reader",0) }
    var bookId by rememberSaveable { mutableStateOf("gen") }
    var chapter by rememberSaveable { mutableStateOf(1) }
    var tab by rememberSaveable { mutableStateOf(startTab) }
    var query by rememberSaveable { mutableStateOf("") }
    var verseQuery by rememberSaveable { mutableStateOf("") }
    var submittedVerseQuery by rememberSaveable { mutableStateOf("") }
    var note by rememberSaveable { mutableStateOf("") }
    val verseHits = remember(scriptureIndex, submittedVerseQuery) { scriptureIndex?.search(submittedVerseQuery).orEmpty() }
    val book=readerBooks.first { it.id==bookId }
    val ref=book.en+" "+chapter
    var bookmarks by remember { mutableStateOf(prefs.getStringSet("bookmarks",emptySet())?.toSet()?:emptySet()) }
    var favorites by remember { mutableStateOf(prefs.getStringSet("favorites",emptySet())?.toSet()?:emptySet()) }
    var notes by remember { mutableStateOf(prefs.all.filterKeys { it.startsWith("note:") }.mapKeys { it.key.removePrefix("note:") }.mapValues { it.value as? String ?: "" }) }
    LaunchedEffect(ref) { note=notes[ref] ?: "" }
    val readerScrollState = rememberScrollState()
    LaunchedEffect(tab) { readerScrollState.scrollTo(0) }
    fun persist(key:String,set:Set<String>) { prefs.edit().putStringSet(key,set).apply() }
    fun share() {
        val payload=ref+"\nBible World\n"+(if(am) "የጥናት ማጣቀሻ፤ የተፈቀደ የጽሑፍ እትም ሲገናኝ ይታያል።" else "Study reference. Scripture text will appear when a licensed edition is connected.")
        context.startActivity(Intent.createChooser(Intent(Intent.ACTION_SEND).apply { type="text/plain"; putExtra(Intent.EXTRA_TEXT,payload) },if(am) "አጋራ" else "Share"))
    }
    fun exportImage() {
        if(Build.VERSION.SDK_INT<29) { Toast.makeText(context,"Image export requires Android 10+",Toast.LENGTH_LONG).show(); return }
        val bitmap=Bitmap.createBitmap(1080,1350,Bitmap.Config.ARGB_8888)
        val canvas=Canvas(bitmap); canvas.drawColor(android.graphics.Color.rgb(250,247,239))
        val title=Paint(3).apply { color=android.graphics.Color.rgb(36,59,99); textSize=62f; typeface=Typeface.DEFAULT_BOLD }
        val body=Paint(3).apply { color=android.graphics.Color.rgb(35,43,55); textSize=40f }
        canvas.drawText("Bible World",72f,130f,body); canvas.drawText(ref,72f,260f,title)
        val text=if(note.isBlank()) (if(am) "የጥናት ማጣቀሻ" else "Personal study reference") else note.take(260)
        text.chunked(34).take(12).forEachIndexed { i,line -> canvas.drawText(line,72f,410f+i*62f,body) }
        val values=ContentValues().apply { put(MediaStore.Images.Media.DISPLAY_NAME,"BibleWorld-"+book.id+"-"+chapter+".png"); put(MediaStore.Images.Media.MIME_TYPE,"image/png"); put(MediaStore.Images.Media.RELATIVE_PATH,"Pictures/Bible World"); put(MediaStore.Images.Media.IS_PENDING,1) }
        val uri=context.contentResolver.insert(MediaStore.Images.Media.EXTERNAL_CONTENT_URI,values)
        val ok=uri?.let { context.contentResolver.openOutputStream(it)?.use { out -> bitmap.compress(Bitmap.CompressFormat.PNG,100,out) } } ?: false
        bitmap.recycle()
        if(ok && uri!=null) { context.contentResolver.update(uri,ContentValues().apply { put(MediaStore.Images.Media.IS_PENDING,0) },null,null); Toast.makeText(context,if(am) "ምስሉ ተቀምጧል" else "Image saved to Pictures/Bible World",Toast.LENGTH_LONG).show() }
        else { if(uri!=null) context.contentResolver.delete(uri,null,null); Toast.makeText(context,if(am) "ምስል ማስቀመጥ አልተሳካም" else "Image export failed",Toast.LENGTH_LONG).show() }
    }

    Column(Modifier.fillMaxWidth().verticalScroll(readerScrollState),verticalArrangement=Arrangement.spacedBy(12.dp)) {
        Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.spacedBy(4.dp)) {
            listOf("READ","BOOKMARKS","FAVORITES","NOTES").forEach { item ->
                OutlinedButton(onClick={tab=item},modifier=Modifier.weight(1f).testTag("reader-tab-"+item.lowercase())) {
                    Text(when(item) { "READ"->if(am) "አንብብ" else "Read"; "BOOKMARKS"->if(am) "ዕልባት" else "Saved"; "FAVORITES"->if(am) "ተወዳጅ" else "Likes"; else->if(am) "ማስታወሻ" else "Notes" },fontSize=10.sp)
                }
            }
        }
        if(tab=="READ") {
            OutlinedTextField(query,{query=it},Modifier.fillMaxWidth().testTag("reader-search"),label={Text(if(am) "መጽሐፍ ወይም ማጣቀሻ ፈልግ" else "Search books or references")},singleLine=true)
            if(query.isNotBlank()) {
                val results=readerBooks.filter { it.en.contains(query,true)||it.am.contains(query,true) }
                Card(Modifier.fillMaxWidth()) { Column(Modifier.padding(8.dp)) {
                    Text(if(am) "የፍለጋ ውጤቶች" else "Search results",fontWeight=FontWeight.Bold)
                    results.take(15).forEach { result ->
                        Row(Modifier.fillMaxWidth().clickable { bookId=result.id; chapter=1; query="" }.testTag("reader-book-result-"+result.id).padding(9.dp),horizontalArrangement=Arrangement.SpaceBetween) {
                            Text(if(am) result.am else result.en); Text(result.chapters.toString(),color=WorldTeal)
                        }
                    }
                    if(results.isEmpty()) Text(if(am) "ውጤት የለም" else "No matching book")
                } }
            }
            Card(Modifier.fillMaxWidth().testTag("reader-verse-search-unavailable"),shape=RoundedCornerShape(18.dp)) {
                Column(Modifier.padding(14.dp),verticalArrangement=Arrangement.spacedBy(8.dp)) {
                    Text(if(am) "በጥቅስ ውስጥ ፈልግ" else "Search Scripture verses",
                        style=MaterialTheme.typography.titleMedium,fontWeight=FontWeight.Bold)
                    Text(
                        scriptureEditionLabel ?: if(am) "የተፈቀደ እትም አልተጫነም" else "No approved Scripture edition installed",
                        modifier=Modifier.testTag("reader-verse-search-edition"),
                        color=WorldTeal,fontWeight=FontWeight.SemiBold
                    )
                    OutlinedTextField(
                        value=verseQuery,
                        onValueChange={verseQuery=it},
                        modifier=Modifier.fillMaxWidth().testTag("reader-verse-search"),
                        enabled=scriptureIndex != null,
                        label={Text(if(am) "ቃል ወይም ሐረግ" else "Word or phrase")},
                        singleLine=true
                    )
                    Button(
                        onClick={submittedVerseQuery=verseQuery},
                        enabled=scriptureIndex != null && verseQuery.isNotBlank(),
                        modifier=Modifier.fillMaxWidth().testTag("reader-verse-search-action")
                    ) { Text(if(am) "ጥቅሶችን ፈልግ" else "Search verses") }
                    if (scriptureIndex == null) {
                        Text(
                            if(am) "የተረጋገጠ የማሰራጨት ፈቃድ ያለው የአማርኛ ጽሑፍ እስኪጫን ድረስ የጥቅስ ፍለጋ አይገኝም። የሐሰት ወይም ያልተፈቀደ ጥቅስ አይታይም።"
                            else "Full-text search is unavailable until a verified, redistributable Scripture edition is installed. No sample or unlicensed verses will be shown.",
                            modifier=Modifier.testTag("reader-verse-search-status"),
                            style=MaterialTheme.typography.bodySmall
                        )
                    } else if (submittedVerseQuery.isNotBlank()) {
                        if (verseHits.isEmpty()) {
                            Text(if(am) "ምንም ጥቅስ አልተገኘም" else "No matching verses")
                        } else {
                            verseHits.forEach { hit ->
                                val hitBook = readerBooks.firstOrNull { it.id == hit.verse.bookId }
                                Card(Modifier.fillMaxWidth()) {
                                    Column(Modifier.padding(10.dp)) {
                                        Text(
                                            (hitBook?.let { if(am) it.am else it.en } ?: hit.verse.bookId) +
                                                " " + hit.verse.chapter + ":" + hit.verse.verse,
                                            fontWeight=FontWeight.Bold
                                        )
                                        Text(hit.verse.text)
                                    }
                                }
                            }
                        }
                    }
                }
            }
            Card(Modifier.fillMaxWidth(),shape=RoundedCornerShape(18.dp)) { Column(Modifier.padding(14.dp),verticalArrangement=Arrangement.spacedBy(8.dp)) {
                Text(if(am) "66 መጻሕፍት" else "66-book catalogue",fontWeight=FontWeight.Bold,color=WorldTeal)
                Text(if(am) book.am else book.en,modifier=Modifier.testTag("reader-book-title"),style=MaterialTheme.typography.headlineSmall,fontWeight=FontWeight.Bold)
                Text(book.testament+" • "+book.chapters+(if(am) " ምዕራፎች" else " chapters"))
                Column(Modifier.height(180.dp).verticalScroll(rememberScrollState())) {
                    readerBooks.forEach { item ->
                        Row(Modifier.fillMaxWidth().clickable { bookId=item.id; chapter=1 }.background(if(item.id==bookId) MaterialTheme.colorScheme.secondary.copy(alpha=.13f) else MaterialTheme.colorScheme.surface).padding(8.dp),horizontalArrangement=Arrangement.SpaceBetween) {
                            Text(if(am) item.am else item.en); Text(item.chapters.toString(),color=WorldTeal)
                        }
                    }
                }
            } }
            Card(Modifier.fillMaxWidth(),shape=RoundedCornerShape(18.dp)) { Column(Modifier.padding(14.dp),verticalArrangement=Arrangement.spacedBy(10.dp)) {
                Text((if(am) "ምዕራፍ " else "Chapter ")+chapter,style=MaterialTheme.typography.titleLarge,fontWeight=FontWeight.Bold)
                Row(Modifier.fillMaxWidth(),horizontalArrangement=Arrangement.SpaceBetween) {
                    OutlinedButton(onClick={if(chapter>1) chapter-- else { val i=readerBooks.indexOf(book); if(i>0){bookId=readerBooks[i-1].id;chapter=readerBooks[i-1].chapters}}},enabled=chapter>1||readerBooks.indexOf(book)>0){Text("‹")}
                    Text(ref,modifier=Modifier.padding(top=12.dp),fontWeight=FontWeight.Bold)
                    OutlinedButton(onClick={if(chapter<book.chapters) chapter++ else {val i=readerBooks.indexOf(book);if(i<readerBooks.lastIndex){bookId=readerBooks[i+1].id;chapter=1}}},enabled=chapter<book.chapters||readerBooks.indexOf(book)<readerBooks.lastIndex){Text("›")}
                }
                Text(if(am) "የምዕራፍ ጽሑፍ" else "Chapter text",fontWeight=FontWeight.Bold)
                Text(if(am) "ለዚህ እትም የተፈቀደ የጽሑፍ ምንጭ ሲገናኝ የጥቅሶች ጽሑፍ እዚህ ይታያል።" else "Verse text will appear when a redistribution-approved Bible edition is connected.")
                Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick={bookmarks=if(ref in bookmarks) bookmarks-ref else bookmarks+ref;persist("bookmarks",bookmarks)},modifier=Modifier.weight(1f).testTag("reader-bookmark")){Text(if(ref in bookmarks) if(am) "ዕልባት አስወግድ" else "Unbookmark" else if(am) "ዕልባት" else "Bookmark")}
                    OutlinedButton(onClick={favorites=if(ref in favorites) favorites-ref else favorites+ref;persist("favorites",favorites)},modifier=Modifier.weight(1f).testTag("reader-favorite")){Text(if(ref in favorites) "♥" else "♡")}
                }
                Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
                    Button(onClick={share()},modifier=Modifier.weight(1f).testTag("reader-share")){Text(if(am) "አጋራ" else "Share")}
                    OutlinedButton(onClick={exportImage()},modifier=Modifier.weight(1f).testTag("reader-export-image")){Text(if(am) "ምስል" else "Export image")}
                }
                Text(if(am) "የግል ማስታወሻ" else "Personal note",fontWeight=FontWeight.Bold)
                OutlinedTextField(note,{note=it},Modifier.fillMaxWidth().testTag("reader-note"),label={Text(if(am) "ማስታወሻዎን ያስገቡ" else "Write a note")},minLines=3)
                Button(onClick={notes=notes+(ref to note);prefs.edit().putString("note:"+ref,note).apply();Toast.makeText(context,if(am) "ተቀምጧል" else "Note saved on this device",Toast.LENGTH_SHORT).show()},modifier=Modifier.fillMaxWidth().testTag("reader-save-note")){Text(if(am) "ማስታወሻ አስቀምጥ" else "Save note")}
            } }
        } else {
            val entries=when(tab) { "BOOKMARKS"->bookmarks; "FAVORITES"->favorites; else->notes.filterValues { it.isNotBlank() }.keys }.sorted()
            Text(when(tab) { "BOOKMARKS"->if(am) "የተቀመጡ ዕልባቶች" else "Bookmarks"; "FAVORITES"->if(am) "ተወዳጅ ማጣቀሻዎች" else "Favorites"; else->if(am) "ማስታወሻዎች" else "Notes" },style=MaterialTheme.typography.titleLarge,fontWeight=FontWeight.Bold)
            if(entries.isEmpty()) Text(if(am) "ገና ምንም አልተቀመጠም።" else "Nothing saved yet.")
            entries.forEach { entry -> Card(Modifier.fillMaxWidth()) { Column(Modifier.padding(12.dp)) {
                Text(entry,modifier=Modifier.testTag("reader-saved-reference-"+entry.replace(" ","-")),fontWeight=FontWeight.Bold)
                if(tab=="NOTES") Text(notes[entry].orEmpty())
                Row(horizontalArrangement=Arrangement.spacedBy(8.dp)) {
                    OutlinedButton(onClick={val found=readerBooks.firstOrNull { entry.startsWith(it.en+" ") };if(found!=null){bookId=found.id;chapter=entry.removePrefix(found.en+" ").toIntOrNull()?:1;tab="READ"}}){Text(if(am) "ክፈት" else "Open")}
                    OutlinedButton(onClick={if(tab=="BOOKMARKS"){bookmarks=bookmarks-entry;persist("bookmarks",bookmarks)}else if(tab=="FAVORITES"){favorites=favorites-entry;persist("favorites",favorites)}else{notes=notes-entry;prefs.edit().remove("note:"+entry).apply()}}){Text(if(am) "አስወግድ" else "Remove")}
                }
            } } }
        }
    }
}
