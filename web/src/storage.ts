export interface FoodItem { id:string; name:string; createdAt:number }
export type FoodStoreName="pantry"|"recipes"|"meals"|"groceries"|"nutrition"|"expenses"|"safety"|"waste"|"scans";
export interface StoredRecord { id:string; [key:string]:unknown }
const DB_NAME="foodwise-local";
const FOOD_STORE="foods";
const FOOD_STORES:FoodStoreName[]=["pantry","recipes","meals","groceries","nutrition","expenses","safety","waste","scans"];
const DB_VERSION=2;
let opening:Promise<IDBDatabase>|undefined;
function db():Promise<IDBDatabase>{
 if(!("indexedDB" in globalThis))return Promise.reject(new Error("IndexedDB unavailable"));
 if(!opening)opening=new Promise((resolve,reject)=>{
  const request=indexedDB.open(DB_NAME,DB_VERSION);
  request.onupgradeneeded=()=>{const d=request.result;if(!d.objectStoreNames.contains(FOOD_STORE))d.createObjectStore(FOOD_STORE,{keyPath:"id"});for(const name of FOOD_STORES)if(!d.objectStoreNames.contains(name))d.createObjectStore(name,{keyPath:"id"});};
  request.onsuccess=()=>{const d=request.result;d.onversionchange=()=>{d.close();opening=undefined;};resolve(d);};
  request.onerror=()=>{opening=undefined;reject(request.error??new Error("Could not open local database"));};
  request.onblocked=()=>{opening=undefined;reject(new Error("Database upgrade is blocked by another open FOODWISE tab. Close other tabs and retry."));};
 });
 return opening;
}
export async function listFoods():Promise<FoodItem[]>{const d=await db();return new Promise((resolve,reject)=>{const r=d.transaction(FOOD_STORE,"readonly").objectStore(FOOD_STORE).getAll();r.onsuccess=()=>resolve((r.result as FoodItem[]).sort((a,b)=>a.name.localeCompare(b.name)));r.onerror=()=>reject(r.error);});}
export async function saveFood(item:FoodItem):Promise<void>{const d=await db();return new Promise((resolve,reject)=>{const tx=d.transaction(FOOD_STORE,"readwrite");tx.objectStore(FOOD_STORE).put(item);tx.oncomplete=()=>resolve();tx.onerror=()=>reject(tx.error);tx.onabort=()=>reject(tx.error??new Error("Food save aborted"));});}
export async function deleteFood(id:string):Promise<void>{const d=await db();return new Promise((resolve,reject)=>{const tx=d.transaction(FOOD_STORE,"readwrite");tx.objectStore(FOOD_STORE).delete(id);tx.oncomplete=()=>resolve();tx.onerror=()=>reject(tx.error);tx.onabort=()=>reject(tx.error??new Error("Food delete aborted"));});}
export async function listRecords<T extends StoredRecord>(store:FoodStoreName):Promise<T[]>{const d=await db();return new Promise((resolve,reject)=>{const r=d.transaction(store,"readonly").objectStore(store).getAll();r.onsuccess=()=>resolve(r.result as T[]);r.onerror=()=>reject(r.error);});}
export async function saveRecord<T extends StoredRecord>(store:FoodStoreName,record:T):Promise<void>{const d=await db();return new Promise((resolve,reject)=>{const tx=d.transaction(store,"readwrite");tx.objectStore(store).put(record);tx.oncomplete=()=>resolve();tx.onerror=()=>reject(tx.error);tx.onabort=()=>reject(tx.error??new Error("Save aborted"));});}
export async function deleteRecord(store:FoodStoreName,id:string):Promise<void>{const d=await db();return new Promise((resolve,reject)=>{const tx=d.transaction(store,"readwrite");tx.objectStore(store).delete(id);tx.oncomplete=()=>resolve();tx.onerror=()=>reject(tx.error);tx.onabort=()=>reject(tx.error??new Error("Delete aborted"));});}
