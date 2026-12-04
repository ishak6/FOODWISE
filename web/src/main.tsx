import React from "react";
import {createRoot} from "react-dom/client";
import "./style.css";
import {deleteFood,listFoods,saveFood} from "./storage";
import type {FoodItem} from "./storage";
import {listRecords} from "./storage";
import Pantry from "./Pantry";
import FunctionalModule from "./FunctionalModule";

if ("serviceWorker" in navigator) {
  window.addEventListener("load", () => {
    void navigator.serviceWorker.register("/FOODWISE/sw.js", {scope: "/FOODWISE/"}).catch(() => undefined);
  });
}

type ModuleInfo = {id:string;name:string;subtitle:string;icon:string;group:string;status:"active"|"partial"|"planned";description:string};
const modules:ModuleInfo[]=[
{id:"dashboard",name:"Overview",subtitle:"Your daily food snapshot",icon:"⌂",group:"Workspace",status:"active",description:"Your personal food and nutrition overview."},
{id:"recipes",name:"Recipe Library",subtitle:"Cookbooks & trusted recipes",icon:"▤",group:"Discover",status:"partial",description:"Save recipes and record cookbook source, author, edition, page and rights metadata."},
{id:"meals",name:"Meal Planner",subtitle:"Plan your week",icon:"▦",group:"Plan",status:"active",description:"Schedule saved recipes or meals by date, meal slot and servings."},
{id:"pantry",name:"My Pantry",subtitle:"Ingredients & expiry",icon:"◫",group:"Manage",status:"active",description:"Track ingredients, quantities, food states and expiry dates."},
{id:"grocery",name:"Grocery Manager",subtitle:"Lists & shopping",icon:"☷",group:"Manage",status:"active",description:"Build shopping lists and add items from your pantry inventory."},
{id:"nutrition",name:"Nutrition",subtitle:"Understand your intake",icon:"◉",group:"Insights",status:"partial",description:"Record nutrient values with a source; unknown values remain blank."},
{id:"budget",name:"Food Budget",subtitle:"Spend with a plan",icon:"৳",group:"Insights",status:"active",description:"Record food expenses and total each currency separately."},
{id:"online-ai",name:"FOODWISE AI",subtitle:"Your food assistant",icon:"✳",group:"Intelligence",status:"active",description:"Connect an OpenAI-compatible chat provider using your own API key."},
{id:"camera",name:"Food Scanner",subtitle:"Recognise food",icon:"▧",group:"Intelligence",status:"partial",description:"Optional image estimates using a configured vision-capable AI provider."},
{id:"studio",name:"Recipe Studio",subtitle:"Create & organise",icon:"✎",group:"Create",status:"partial",description:"Create and store your own recipes with source and rights metadata."},
{id:"safety",name:"Food Safety",subtitle:"Allergens & storage",icon:"♡",group:"Wellbeing",status:"partial",description:"Store personal allergen notes and check pasted ingredient text for exact matches."},
{id:"waste",name:"Food Waste",subtitle:"Use what you have",icon:"↻",group:"Wellbeing",status:"partial",description:"Record leftovers, use-by reminders and whether food was used or discarded."},
{id:"sync",name:"Backup & Restore",subtitle:"Move data between devices",icon:"☁",group:"Account",status:"partial",description:"Manual local data export and restore are available; automatic encrypted cloud sync is not configured."},
{id:"settings",name:"Settings",subtitle:"Make it yours",icon:"⚙",group:"Account",status:"active",description:"Theme, language, units, privacy and local data controls."}
];
const groups=["Workspace","Discover","Plan","Manage","Insights","Intelligence","Create","Wellbeing","Account"];
function App(){
 const[active,setActive]=React.useState("dashboard");
 const[food,setFood]=React.useState("");
 const[items,setItems]=React.useState<FoodItem[]>([]);
 const[error,setError]=React.useState("");
 type ThemePreference="light"|"dark"|"system";
 const[theme,setTheme]=React.useState<ThemePreference>(()=>{const saved=localStorage.getItem("foodwise-theme");return saved==="light"||saved==="dark"||saved==="system"?saved:"system";});
 const[effectiveTheme,setEffectiveTheme]=React.useState<"light"|"dark">(()=>window.matchMedia("(prefers-color-scheme: dark)").matches?"dark":"light");
 const[query,setQuery]=React.useState("");
 const[menuOpen,setMenuOpen]=React.useState(false);
 const[mobileSearchOpen,setMobileSearchOpen]=React.useState(false);
 React.useEffect(()=>{listFoods().then(setItems).catch(()=>setError("This browser could not open local storage."));},[]);
 React.useEffect(()=>{
  const media=window.matchMedia("(prefers-color-scheme: dark)");
  const apply=()=>{const next=theme==="system"?(media.matches?"dark":"light"):theme;setEffectiveTheme(next);document.documentElement.dataset.theme=next;};
  apply();
  media.addEventListener("change",apply);
  localStorage.setItem("foodwise-theme",theme);
  return()=>media.removeEventListener("change",apply);
 },[theme]);
 React.useEffect(()=>{const onKeyDown=(event:KeyboardEvent)=>{if(event.key==="Escape"){setMenuOpen(false);setMobileSearchOpen(false);setQuery("");}};window.addEventListener("keydown",onKeyDown);return()=>window.removeEventListener("keydown",onKeyDown);},[]);
 async function addFood(e?:React.FormEvent){e?.preventDefault();const name=food.trim();if(!name)return;try{await saveFood({id:crypto.randomUUID(),name,createdAt:Date.now()});setItems(await listFoods());setFood("");setError("");}catch{setError("Could not save this food on this device.");}}
 async function removeFood(id:string){try{await deleteFood(id);setItems(await listFoods());}catch{setError("Could not remove this food.");}}
 const current=modules.find(m=>m.id===active)??modules[0];
 const filtered=modules.filter(m=>(m.name+" "+m.subtitle).toLowerCase().includes(query.toLowerCase()));
 const choose=(id:string)=>{setActive(id);setMenuOpen(false);setMobileSearchOpen(false);setQuery("");};
 return <div className="app-shell">
  <aside className={menuOpen?"sidebar open":"sidebar"}>
   <button className="brand" onClick={()=>choose("dashboard")} aria-label="FOODWISE home"><span className="brand-mark">f</span><span><b>FOODWISE</b><small>FOOD & NUTRITION</small></span></button>
   <div className="workspace-label">YOUR WORKSPACE</div>
   <nav>{groups.map(group=>{const entries=modules.filter(m=>m.group===group);if(!entries.length)return null;return <div className="nav-group" key={group}><div className="nav-heading">{group}</div>{entries.map(m=><button key={m.id} className={"nav-link "+(active===m.id?"selected":"")} onClick={()=>choose(m.id)}><span className="nav-icon">{m.icon}</span><span>{m.name}</span>{m.status!=="active"&&<i className="nav-dot"/>}</button>)}</div>})}</nav>
   <div className="sidebar-bottom"><div className="local-card"><span className="local-icon">✓</span><div><b>Private by default</b><small>Your foods stay on this device</small></div></div><div className="profile-row"><div className="avatar">G</div><div><b>Guest workspace</b><small>No account required</small></div><span className="more">···</span></div></div>
  </aside>
  {menuOpen&&<button className="scrim" onClick={()=>setMenuOpen(false)} aria-label="Close menu"/>}
  <main className="main-area">
   <header className="topbar"><div className="top-left"><button className="mobile-menu" onClick={()=>setMenuOpen(true)} aria-label="Open navigation" aria-expanded={menuOpen}>☰</button><div className="breadcrumb">Workspace <span>/</span> <b>{current.name}</b></div></div><div className="top-actions"><label className={"search-box "+(mobileSearchOpen?"is-open":"")}><span>⌕</span><input autoFocus={mobileSearchOpen} value={query} onChange={e=>setQuery(e.target.value)} placeholder="Search modules..." aria-label="Search modules"/></label><button className="icon-button mobile-search-toggle" onClick={()=>setMobileSearchOpen(v=>!v)} aria-label={mobileSearchOpen?"Close search":"Open search"} aria-expanded={mobileSearchOpen}>⌕</button><button className="icon-button theme-toggle" onClick={()=>setTheme(effectiveTheme==="light"?"dark":"light")} aria-label="Toggle theme">{effectiveTheme==="light"?"☾":"☀"}</button><div className="top-avatar">G</div></div></header>
   <div className="page-content">
    {query?<section className="search-results"><div className="eyebrow">MODULE SEARCH</div><h2>Find a workspace</h2><div className="module-grid">{filtered.map(m=><ModuleCard key={m.id} item={m} onClick={()=>choose(m.id)}/>)}</div>{!filtered.length&&<p className="muted">No modules match “{query}”.</p>}</section>:active==="dashboard"?<Dashboard items={items} food={food} setFood={setFood} addFood={addFood} removeFood={removeFood} error={error} choose={choose}/>:active==="settings"?<Settings theme={theme} setTheme={setTheme}/>:active==="pantry"?<Pantry/>:<FunctionalModule id={active}/>}
    <footer className="page-footer"><span>© 2026 FOODWISE</span><span>Guest mode · Local-first · Built for better food choices</span></footer>
   </div>
  </main>
 </div>;
}
function ModuleCard({item,onClick}:{item:ModuleInfo;onClick:()=>void}){return <button className="module-card" onClick={onClick}><span className="module-icon">{item.icon}</span><span className="module-copy"><b>{item.name}</b><small>{item.subtitle}</small></span><span className={item.status==="active"?"status-live":"status-planned"}>{item.status==="active"?"Ready":item.status==="partial"?"Partial":"Planned"}</span><span className="card-arrow">↗</span></button>}
function Dashboard({items,food,setFood,addFood,removeFood,error,choose}:{items:FoodItem[];food:string;setFood:(v:string)=>void;addFood:(e?:React.FormEvent)=>void;removeFood:(id:string)=>void;error:string;choose:(id:string)=>void}){
 const[counts,setCounts]=React.useState({pantry:0,meals:0,recipes:0,groceries:0,nutrition:0,expenses:0});
 React.useEffect(()=>{let live=true;Promise.all([listRecords("pantry"),listRecords("meals"),listRecords("recipes"),listRecords("groceries"),listRecords("nutrition"),listRecords("expenses")]).then(([pantry,meals,recipes,groceries,nutrition,expenses])=>{if(live)setCounts({pantry:pantry.length,meals:meals.length,recipes:recipes.length,groceries:groceries.length,nutrition:nutrition.length,expenses:expenses.length});}).catch(()=>undefined);return()=>{live=false;};},[]);
 const date=new Intl.DateTimeFormat(undefined,{weekday:"long",month:"long",day:"numeric"}).format(new Date());
 return <><section className="welcome-row"><div><div className="eyebrow">{date.toUpperCase()}</div><h1>A healthier plate<br/><em>starts here.</em></h1><p>Your personal space to plan, understand and enjoy the food you eat.</p><button className="primary-button" onClick={()=>document.getElementById("add-food")?.focus()}>＋ Add a food</button></div><div className="hero-art" aria-hidden="true"><div className="plate"><div className="plate-inner"><span className="leaf leaf-one">✦</span><span className="leaf leaf-two">✿</span><span className="leaf leaf-three">❋</span><span className="plate-dot"/></div></div><span className="art-caption">EAT WELL · LIVE WISELY</span></div></section>
 <div className="section-heading"><div><div className="eyebrow">YOUR OVERVIEW</div><h2>Today at a glance</h2></div><span className="date-chip">● &nbsp;Personal workspace</span></div>
 <section className="stat-grid"><Stat label="Foods saved" value={String(items.length)} detail="In your personal list" icon="◫"/><Stat label="Meal plans" value={String(counts.meals)} detail="Saved meal entries" icon="▦"/><Stat label="Nutrition log" value={String(counts.nutrition)} detail="Saved nutrition entries" icon="◉"/><Stat label="Food budget" value={String(counts.expenses)} detail="Recorded food expenses" icon="৳"/></section>
 <div className="content-grid"><section className="panel food-panel"><div className="panel-heading"><div><div className="eyebrow">YOUR PERSONAL LIST</div><h3>My foods <span className="count">{items.length}</span></h3></div><span className="panel-symbol">◫</span></div><p className="panel-intro">Keep a simple list of foods you eat or want to track.</p><form className="add-form" onSubmit={addFood}><input id="add-food" value={food} onChange={e=>setFood(e.target.value)} placeholder="e.g. Brown rice, lentils..." aria-label="Food name"/><button className="primary-button" type="submit">Add food</button></form>{error&&<p className="error-text" role="alert">{error}</p>}{items.length===0?<div className="empty-state"><span>✧</span><b>Your list is ready for a fresh start</b><small>Add your first food to begin building your personal food space.</small></div>:<ul className="food-list">{items.slice().sort((a,b)=>b.createdAt-a.createdAt).map(item=><li key={item.id}><span className="food-bullet">•</span><span>{item.name}</span><button onClick={()=>removeFood(item.id)} aria-label={"Remove "+item.name}>Remove</button></li>)}</ul>}</section>
 <section className="panel focus-panel"><div className="eyebrow">A GOOD PLACE TO START</div><h3>Build your food routine, one step at a time.</h3><p>Add ingredients to your pantry, save recipes, plan meals and build a shopping list. These workspaces now use the shared local food database.</p><div className="focus-illustration"><span>🥬</span><span>🥕</span><span>🍋</span><span>🥑</span></div><button className="text-button" onClick={()=>choose("pantry")}>Explore your pantry <span>→</span></button></section></div>
 <div className="section-heading module-heading"><div><div className="eyebrow">THE FOODWISE TOOLKIT</div><h2>Everything in one place</h2><p>Explore FOODWISE food and planning modules.</p></div><button className="text-button" onClick={()=>choose("settings")}>Preferences →</button></div>
 <div className="module-grid">{modules.filter(m=>m.id!=="dashboard"&&m.id!=="settings").map(m=><ModuleCard key={m.id} item={m} onClick={()=>choose(m.id)}/>)}</div>
 <section className="privacy-strip"><span className="privacy-icon">⌑</span><div><b>Your data belongs to you</b><p>Food records are stored locally in this browser. Cloud sync is optional and is not active in this build.</p></div><span className="privacy-tag">LOCAL-FIRST</span></section>
 </>;
}
function Stat({label,value,detail,icon}:{label:string;value:string;detail:string;icon:string}){return <div className="stat-card"><div className="stat-top"><span>{label}</span><i>{icon}</i></div><strong>{value}</strong><small>{detail}</small></div>}
function ModulePage({item,onBack}:{item:ModuleInfo;onBack:()=>void}){return <section className="module-detail"><button className="back-link" onClick={onBack}>← Back to overview</button><div className="detail-icon">{item.icon}</div><div className="eyebrow">{item.group.toUpperCase()} MODULE</div><h1>{item.name}</h1><p className="detail-subtitle">{item.description}</p><div className="implementation-note"><span className="note-icon">✦</span><div><b>{item.status==="active"?"Available in this build":"Implementation planned"}</b><p>{item.status==="active"?"This module is part of the current website foundation.":"This module is included in the product roadmap, but its working features are not yet implemented. It will be delivered in its milestone with real data, validation and tested interactions."}</p></div></div><div className="detail-checklist"><h3>Module principles</h3><ul><li>Responsive layout for desktop and mobile</li><li>Local-first data handling where applicable</li><li>Clear empty, loading, error and success states</li><li>Evidence-backed information; unknown values stay unknown</li></ul></div></section>}
function Settings({theme,setTheme}:{theme:"light"|"dark"|"system";setTheme:(v:"light"|"dark"|"system")=>void}){return <section className="settings-page"><div className="eyebrow">PREFERENCES</div><h1>Settings</h1><p>Make FOODWISE feel right for you.</p><div className="setting-row"><div><b>Appearance</b><small>Choose light, dark, or follow your device setting.</small></div><div className="theme-switch"><button aria-pressed={theme==="light"} className={theme==="light"?"chosen":""} onClick={()=>setTheme("light")}>☀ Light</button><button aria-pressed={theme==="dark"} className={theme==="dark"?"chosen":""} onClick={()=>setTheme("dark")}>☾ Dark</button><button aria-pressed={theme==="system"} className={theme==="system"?"chosen":""} onClick={()=>setTheme("system")}>◐ System</button></div></div><div className="setting-row"><div><b>Privacy</b><small>Food records stay in this browser on this device.</small></div><span className="status-live">Local-first</span></div><div className="setting-row"><div><b>Account & cloud sync</b><small>Optional sign-in and sync are not enabled in this build.</small></div><span className="status-planned">Planned</span></div></section>}
createRoot(document.getElementById("root")!).render(<React.StrictMode><App/></React.StrictMode>);
